package com.EventNotificator.EventNotificator.Notifications;

import com.EventNotificator.EventNotificator.EventChanges.EventChangesMessageEntity;
import org.springframework.stereotype.Component;

@Component
public class NotificationConverter {

    public EventChangesMessageEntity toEntity(Notification notification) {
        return null;
    }

    public Notification toDomain(NotificationEntity notificationEntity) {
        return null;
    }

    //todo

}
