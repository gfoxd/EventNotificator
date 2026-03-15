package com.EventNotificator.EventNotificator.Notifications;

import com.EventNotificator.EventNotificator.EventChanges.EventChangesMessageDto;

import java.time.OffsetDateTime;

public record NotificationDto(

        Long id,
        OffsetDateTime offsetDateTime,
        Boolean readed,
        Long userId,
        Long EventChangesMessageId,
        EventChangesMessageDto eventChangesMessageDto

) {
}
