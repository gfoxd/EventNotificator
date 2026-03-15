package com.EventNotificator.EventNotificator.Notifications;


import com.EventNotificator.EventNotificator.EventChanges.EventChangesMessage;

import java.time.OffsetDateTime;

public record Notification(

        Long id,
        OffsetDateTime offsetDateTime,
        Boolean readed,
        Long userId,
        Long EventChangesMessageId,
        EventChangesMessage eventChangesMessage

) {
}
