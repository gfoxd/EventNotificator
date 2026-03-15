package com.EventNotificator.EventNotificator.Notifications;

import com.EventNotificator.EventNotificator.EventChanges.EventChangesMessage;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.time.OffsetDateTime;
import java.util.ArrayList;
import java.util.List;

@Service
public class NotificationsService {

    private final NotificationRepository notificationRepository;
    private final NotificationConverter notificationConverter;

    public NotificationsService(
            NotificationRepository notificationRepository,
            NotificationConverter notificationConverter
    ) {
        this.notificationRepository = notificationRepository;
        this.notificationConverter = notificationConverter;
    }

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

    public Notification saveNotification(Notification notification) {
        NotificationEntity notificationEntity = notificationRepository.save(
                notificationConverter.toEntity(notification)
        );

        return notificationConverter.toDomain(notificationEntity);
    }

    @Transactional
    public void deleteOldNotifications() {

        notificationRepository.deleteNotificationsOlderThanWeek(OffsetDateTime.now().minusWeeks(1));

    }

}
