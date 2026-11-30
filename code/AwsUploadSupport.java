package interview;

import java.nio.file.Path;
import java.time.Duration;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import software.amazon.awssdk.core.sync.RequestBody;
import software.amazon.awssdk.regions.Region;
import software.amazon.awssdk.services.s3.S3Client;
import software.amazon.awssdk.services.s3.model.PutObjectRequest;
import software.amazon.awssdk.services.s3.model.ServerSideEncryption;
import software.amazon.awssdk.services.s3.presigner.S3Presigner;
import software.amazon.awssdk.services.s3.presigner.model.PresignedPutObjectRequest;
import software.amazon.awssdk.services.s3.presigner.model.PutObjectPresignRequest;

// K20_BEGIN
public final class AwsUploadSupport implements AutoCloseable {
    private final S3Client s3;
    private final S3Presigner presigner;
    private final String bucket, kmsKeyArn;
    public record Upload(String key, String url,
                         Map<String, List<String>> requiredSignedHeaders) {}

    public AwsUploadSupport(Region region, String bucket, String kmsKeyArn) {
        this.bucket = bucket;
        this.kmsKeyArn = kmsKeyArn;
        // Default credential chain; use a workload role in AWS.
        this.s3 = S3Client.builder().region(region)
            .overrideConfiguration(c -> c
                .apiCallTimeout(Duration.ofSeconds(30))
                .apiCallAttemptTimeout(Duration.ofSeconds(10))).build();
        this.presigner = S3Presigner.builder().region(region).build();
    }
    public Upload authorizePdfUpload(String authorizedTenant) {
        if (!authorizedTenant.matches("[A-Za-z0-9_-]{1,64}")) {
            throw new IllegalArgumentException("tenant identifier");
        }
        String key = "quarantine/" + authorizedTenant + "/" + UUID.randomUUID();
        PutObjectRequest request = PutObjectRequest.builder()
            .bucket(bucket).key(key).contentType("application/pdf")
            .serverSideEncryption(ServerSideEncryption.AWS_KMS)
            .ssekmsKeyId(kmsKeyArn).build();
        PresignedPutObjectRequest signed = presigner.presignPutObject(
            PutObjectPresignRequest.builder().putObjectRequest(request)
                .signatureDuration(Duration.ofMinutes(5)).build());
        return new Upload(key, signed.url().toString(), signed.signedHeaders());
    }
    public void uploadLocalPdf(String serverGeneratedKey, Path path) {
        s3.putObject(PutObjectRequest.builder().bucket(bucket)
            .key(serverGeneratedKey).contentType("application/pdf")
            .serverSideEncryption(ServerSideEncryption.AWS_KMS)
            .ssekmsKeyId(kmsKeyArn).build(), RequestBody.fromFile(path));
    }
    @Override public void close() {
        try { presigner.close(); } finally { s3.close(); }
    }
}
// K20_END
