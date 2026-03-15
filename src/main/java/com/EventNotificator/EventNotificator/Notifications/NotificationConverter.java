package com.EventNotificator.EventNotificator.Notifications;

import com.EventNotificator.EventNotificator.EventChanges.EventChangesMessage;
import com.EventNotificator.EventNotificator.EventChanges.EventChangesMessageConverter;
import com.EventNotificator.EventNotificator.EventChanges.EventChangesMessageDto;
import org.springframework.stereotype.Component;

@Component
public class NotificationConverter {

    private final EventChangesMessageConverter eventChangesMessageConverter;

    public NotificationConverter(
            EventChangesMessageConverter eventChangesMessageConverter
    ) {
        this.eventChangesMessageConverter = eventChangesMessageConverter;
    }

    public NotificationEntity toEntity(Notification notification) {
        NotificationEntity entity = new NotificationEntity();
        entity.setId(notification.id());
        entity.setOffsetDateTime(notification.offsetDateTime());
        entity.setReaded(notification.readed());
        entity.setUserId(notification.userId());
        entity.setEventChangesMessageEntity(
                eventChangesMessageConverter.toEntity(notification.eventChangesMessage())
        );
        return entity;
    }

    public Notification toDomain(NotificationEntity notificationEntity) {
        EventChangesMessage eventChangesMessage = eventChangesMessageConverter.toDomain(
                notificationEntity.getEventChangesMessageEntity()
        );
        return new Notification(
                notificationEntity.getId(),
                notificationEntity.getOffsetDateTime(),
                notificationEntity.getReaded(),
                notificationEntity.getUserId(),
                notificationEntity.getEventChangesMessageId(),
                eventChangesMessage
        );
    }

    public Notification toDomain(NotificationDto notificationDto) {
        EventChangesMessage eventChangesMessage = eventChangesMessageConverter.toDomain(
                notificationDto.eventChangesMessageDto()
        );
        return new Notification(
                notificationDto.id(),
                notificationDto.offsetDateTime(),
                notificationDto.readed(),
                notificationDto.userId(),
                notificationDto.EventChangesMessageId(),
                eventChangesMessage
        );
    }

    public NotificationDto toDto(Notification notification) {
        EventChangesMessageDto eventChangesMessageDto = notification.eventChangesMessage() != null ?
                eventChangesMessageConverter.toDto(notification.eventChangesMessage()) : null;
        return new NotificationDto(
                notification.id(),
                notification.offsetDateTime(),
                notification.readed(),
                notification.userId(),
                notification.EventChangesMessageId(),
                eventChangesMessageDto
        );
    }

    public NotificationDto toDto(NotificationEntity notificationEntity) {
        EventChangesMessageDto eventChangesMessageDto = notificationEntity.getEventChangesMessageEntity() != null ?
                eventChangesMessageConverter.toDto(
                        eventChangesMessageConverter.toDomain(notificationEntity.getEventChangesMessageEntity())
                ) : null;
        return new NotificationDto(
                notificationEntity.getId(),
                notificationEntity.getOffsetDateTime(),
                notificationEntity.getReaded(),
                notificationEntity.getUserId(),
                notificationEntity.getEventChangesMessageId(),
                eventChangesMessageDto
        );
    }
}
