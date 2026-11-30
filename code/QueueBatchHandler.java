package interview;

import java.util.ArrayList;
import java.util.List;
import com.amazonaws.services.lambda.runtime.Context;
import com.amazonaws.services.lambda.runtime.RequestHandler;
import com.amazonaws.services.lambda.runtime.events.SQSEvent;
import com.amazonaws.services.lambda.runtime.events.SQSBatchResponse;

// Composition template: a deployment wrapper must construct a real Processor.
// It intentionally has no no-argument constructor that pretends to process work.
// K21_BEGIN
public final class QueueBatchHandler
        implements RequestHandler<SQSEvent, SQSBatchResponse> {
    public interface Processor {
        // Commit dedup record + business state atomically before returning.
        void applyAtomically(String body) throws Exception;
    }
    private final Processor processor;
    private final boolean fifo;
    public QueueBatchHandler(Processor processor, boolean fifo) {
        this.processor = java.util.Objects.requireNonNull(processor);
        this.fifo = fifo;
    }
    @Override public SQSBatchResponse handleRequest(SQSEvent event, Context ctx) {
        List<SQSBatchResponse.BatchItemFailure> failures = new ArrayList<>();
        boolean stop = false;
        for (SQSEvent.SQSMessage message : event.getRecords()) {
            if (!stop) {
                try {
                    processor.applyAtomically(message.getBody());
                    continue;
                } catch (Exception failure) {
                    // Use a safe error code in a real structured logger.
                    ctx.getLogger().log("Processing failed for messageId="
                                        + message.getMessageId());
                    stop = fifo;
                }
            }
            failures.add(new SQSBatchResponse.BatchItemFailure(
                message.getMessageId()));
        }
        return new SQSBatchResponse(failures);
    }
}
// K21_END
