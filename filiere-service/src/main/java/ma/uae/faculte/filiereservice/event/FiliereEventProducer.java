
package ma.uae.faculte.filiereservice.event;

import tools.jackson.databind.json.JsonMapper;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.kafka.support.SendResult;
import org.springframework.stereotype.Component;

import java.util.concurrent.CompletableFuture;

@Component
public class FiliereEventProducer {

    private static final Logger log =
            LoggerFactory.getLogger(FiliereEventProducer.class);

    private static final String TOPIC = "faculte.filieres.v1";

    private final KafkaTemplate<String, String> kafkaTemplate;
    private final JsonMapper jsonMapper;

    public FiliereEventProducer(
            KafkaTemplate<String, String> kafkaTemplate,
            JsonMapper jsonMapper) {
        this.kafkaTemplate = kafkaTemplate;
        this.jsonMapper = jsonMapper;
    }

    public void publish(FiliereEvent event) {

        try {
            String message = jsonMapper.writeValueAsString(event);

            CompletableFuture<SendResult<String, String>> future =
                    kafkaTemplate.send(
                            TOPIC,
                            String.valueOf(event.id()),
                            message
                    );

            future.whenComplete((result, exception) -> {

                if (exception != null) {
                    log.error(
                            "Échec de publication Kafka : type={}, id={}",
                            event.type(),
                            event.id(),
                            exception
                    );
                } else {
                    log.info(
                            "Événement Kafka envoyé : type={}, id={}, partition={}, offset={}",
                            event.type(),
                            event.id(),
                            result.getRecordMetadata().partition(),
                            result.getRecordMetadata().offset()
                    );
                }
            });

        } catch (Exception exception) {
            log.error(
                    "Erreur de sérialisation de l'événement Kafka",
                    exception
            );
        }
    }
}
