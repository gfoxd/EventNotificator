package com.EventNotificator.EventNotificator.Notifications;

import org.springframework.stereotype.Component;

@Component
public class NotificationConverter {

    public NotificationEntity toEntity(Notification notification) {
        NotificationEntity entity = new NotificationEntity();
        entity.setId(notification.id());
        entity.setOffsetDateTime(notification.offsetDateTime());
        entity.setReaded(notification.readed());
        entity.setUserId(notification.userId());
        entity.setEventChangesMessageId(notification.EventChangesMessageId());
        return entity;
    }

    public Notification toDomain(NotificationEntity notificationEntity) {
        return new Notification(
                notificationEntity.getId(),
                notificationEntity.getOffsetDateTime(),
                notificationEntity.getReaded(),
                notificationEntity.getUserId(),
                notificationEntity.getEventChangesMessageId()
        );
    }

    public Notification toDomain(NotificationDto notificationDto) {
        return new Notification(
                notificationDto.id(),
                notificationDto.offsetDateTime(),
                notificationDto.readed(),
                notificationDto.userId(),
                notificationDto.EventChangesMessageId()
        );
    }

    public NotificationDto toDto(Notification notification) {
        return new NotificationDto(
                notification.id(),
                notification.offsetDateTime(),
                notification.readed(),
                notification.userId(),
                notification.EventChangesMessageId()
        );
    }
}
