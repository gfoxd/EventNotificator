package com.EventNotificator.EventNotificator.Notifications;

import java.time.OffsetDateTime;

public record Notification(

        Long id,
        OffsetDateTime offsetDateTime,
        Boolean readed,
        Long userId,
        Long EventChangesMessageId

) {
}
