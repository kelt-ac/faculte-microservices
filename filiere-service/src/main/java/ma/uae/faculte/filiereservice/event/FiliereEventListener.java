
package ma.uae.faculte.filiereservice.event;

import org.springframework.stereotype.Component;
import org.springframework.transaction.event.TransactionPhase;
import org.springframework.transaction.event.TransactionalEventListener;

@Component
public class FiliereEventListener {

    private final FiliereEventProducer producer;

    public FiliereEventListener(FiliereEventProducer producer) {
        this.producer = producer;
    }

    @TransactionalEventListener(
            phase = TransactionPhase.AFTER_COMMIT
    )
    public void handle(FiliereEvent event) {

        producer.publish(event);
    }
}
