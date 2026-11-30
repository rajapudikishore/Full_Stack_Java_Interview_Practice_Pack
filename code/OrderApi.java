package interview;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import java.net.URI;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.util.HexFormat;
import java.util.UUID;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Isolation;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

// Java 17 / Spring Boot 3 integration template. See README for dependencies.
// K19A_BEGIN
@RestController
@RequestMapping("/orders")
public class OrderApi {
    private final OrderStore store;
    public OrderApi(OrderStore store) { this.store = store; }

    public record NewOrder(
        @NotBlank @Pattern(regexp = "[A-Z0-9_-]{1,64}") String productId,
        @Min(1) int quantity) {}
    public record OrderResult(UUID id, String status) {}

    @PostMapping
    public ResponseEntity<OrderResult> create(
        @RequestHeader("Idempotency-Key") String key,
        @Valid @RequestBody NewOrder body,
        @AuthenticationPrincipal Jwt jwt) {
        if (key.isBlank() || key.length() > 128) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Invalid key");
        }
        String tenant = jwt == null ? null : jwt.getClaimAsString("tenant_id");
        if (tenant == null || tenant.isBlank()) {
            throw new ResponseStatusException(HttpStatus.FORBIDDEN);
        }
        OrderResult result = store.create(tenant, key, body);
        return ResponseEntity.created(URI.create("/orders/" + result.id()))
                .body(result);
    }
}
// K19A_END

// K19B_BEGIN
@Service
class OrderStore {
    private final JdbcTemplate jdbc;
    OrderStore(JdbcTemplate jdbc) { this.jdbc = jdbc; }

    @Transactional(isolation = Isolation.READ_COMMITTED)
    public OrderApi.OrderResult create(String tenant, String key,
                                      OrderApi.NewOrder body) {
        String hash = sha256(body.productId() + "\n" + body.quantity());
        int inserted = jdbc.update("""
            INSERT INTO order_idempotency(tenant_id, idem_key, request_hash)
            VALUES (?, ?, ?) ON CONFLICT (tenant_id, idem_key) DO NOTHING
            """, tenant, key, hash);
        if (inserted == 0) {
            // PostgreSQL conflict waits for the competing transaction.
            // This subsequent READ COMMITTED statement sees its committed row.
            return jdbc.queryForObject("""
                SELECT request_hash, order_id, response_status
                FROM order_idempotency WHERE tenant_id=? AND idem_key=?
                """, (rs, row) -> {
                    if (!hash.equals(rs.getString("request_hash"))) {
                        throw new ResponseStatusException(HttpStatus.CONFLICT,
                                                          "Key reused for different request");
                    }
                    return new OrderApi.OrderResult(
                        rs.getObject("order_id", UUID.class),
                        rs.getString("response_status"));
                }, tenant, key);
        }
        UUID orderId = UUID.randomUUID();
        jdbc.update("""
            INSERT INTO orders(id, tenant_id, product_id, quantity, status)
            VALUES (?, ?, ?, ?, 'PENDING')
            """, orderId, tenant, body.productId(), body.quantity());
        jdbc.update("""
            INSERT INTO outbox(event_id, aggregate_id, event_type, payload)
            VALUES (?, ?, 'OrderAccepted',
              jsonb_build_object('orderId', CAST(? AS text),
                                 'tenantId', CAST(? AS text)))
            """, UUID.randomUUID(), orderId, orderId.toString(), tenant);
        jdbc.update("""
            UPDATE order_idempotency SET order_id=?, response_status='PENDING'
            WHERE tenant_id=? AND idem_key=?
            """, orderId, tenant, key);
        return new OrderApi.OrderResult(orderId, "PENDING");
    }

    private static String sha256(String input) {
        try {
            return HexFormat.of().formatHex(MessageDigest.getInstance("SHA-256")
                .digest(input.getBytes(StandardCharsets.UTF_8)));
        } catch (java.security.NoSuchAlgorithmException impossible) {
            throw new IllegalStateException(impossible);
        }
    }
}
// K19B_END
