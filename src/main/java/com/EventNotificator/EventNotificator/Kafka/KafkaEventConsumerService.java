package com.EventNotificator.EventNotificator.Kafka;

import com.EventNotificator.EventNotificator.EventChanges.EventChangesMassageRepository;
import com.EventNotificator.EventNotificator.EventChanges.EventChangesMessage;
import com.EventNotificator.EventNotificator.EventChanges.EventChangesMessageConverter;
import com.EventNotificator.EventNotificator.Notifications.Notification;
import com.EventNotificator.EventNotificator.Notifications.NotificationsService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

import java.time.OffsetDateTime;

@Service
public class KafkaEventConsumerService {

    private final Logger log = LoggerFactory.getLogger(KafkaEventConsumerService.class);

    private final NotificationsService notificationsService;
    private final EventChangesMassageRepository eventChangesMassageRepository;
    private final EventChangesMessageConverter eventChangesMessageConverter;

    public KafkaEventConsumerService(
            NotificationsService notificationsService,
            EventChangesMassageRepository eventChangesMassageRepository,
            EventChangesMessageConverter eventChangesMessageConverter
    ) {
        this.notificationsService = notificationsService;
        this.eventChangesMassageRepository = eventChangesMassageRepository;
        this.eventChangesMessageConverter = eventChangesMessageConverter;
    }

    @KafkaListener(
            topics = "event-changes",
            groupId = "event-changes-group"
    )
    public void consume(EventChangesMessage eventChangesMessage) {
        log.info("Received event changes message: {}", eventChangesMessage);

        EventChangesMessage eventChangesMessageAfterSave = eventChangesMessageConverter.toDomain(
                eventChangesMassageRepository.save(
                    eventChangesMessageConverter.toEntity(eventChangesMessage)
        ));

        Integer numberOfRegisteredUsers = eventChangesMessageAfterSave.getRegisteredUserIds().size();

        for (Integer i = 0; i < numberOfRegisteredUsers; i++) {
            Notification notification = new Notification(
                    null,
                    OffsetDateTime.now(),
                    false,
                    eventChangesMessageAfterSave.getRegisteredUserIds().get(i),
                    eventChangesMessageAfterSave.getId(),
                    eventChangesMessageAfterSave
                    );

            notificationsService.saveNotification(notification);
        }

        //todo проверить работу

    }

}
