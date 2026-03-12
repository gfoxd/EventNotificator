package com.EventNotificator.EventNotificator.Exeptions;

import java.time.LocalDateTime;

public record ServerErrorDto (
        String message,
        String detailedMessage,
        LocalDateTime dateTime
) {

}

