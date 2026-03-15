package com.EventNotificator.EventNotificator.Notifications;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import java.util.List;

public class NotificationIdsRequest {

    @NotNull(message = "List of notification IDs cannot be null")
    @NotEmpty(message = "List of notification IDs cannot be empty")
    private List<Long> notificationIds;

    public List<Long> getNotificationIds() {
        return notificationIds;
    }

    public void setNotificationIds(List<Long> notificationIds) {
        this.notificationIds = notificationIds;
    }
}
