package com.EventNotificator.EventNotificator.Notifications;

import com.EventNotificator.EventNotificator.EventChanges.EventChangesMessage;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class NotificationsService {

    public List<EventChangesMessage> getUnreadNotificationsByUserToken(
            String token
    ) {
        List<EventChangesMessage> eventChangesMessageList = new ArrayList<>();

        return eventChangesMessageList;
    }

    @Transactional
    public void markNotificationsAsRead(
            String token,
            List<Long> idOfReadNotifications
    ) {

    }

}
