package com.EventNotificator.EventNotificator.Kafka;

import com.EventNotificator.EventNotificator.EventChanges.EventChangesMessage;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class KafkaEventConsumerService {

    private final Logger log = LoggerFactory.getLogger(KafkaEventConsumerService.class);

    @KafkaListener(
            topics = "event-changes",
            groupId = "event-changes-group"
    )
    public void consume(EventChangesMessage eventChangesMessage) {
        log.info("Received event changes message: {}", eventChangesMessage);

        System.out.println("Получено сообщение: " + eventChangesMessage);
    }

}
