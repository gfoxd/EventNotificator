package com.EventNotificator.EventNotificator.Notifications;

import com.EventNotificator.EventNotificator.Security.JwtUtil;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.time.OffsetDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class NotificationsService {

    private final NotificationRepository notificationRepository;
    private final NotificationConverter notificationConverter;
    private final JwtUtil jwtUtil;

    public NotificationsService(
            NotificationRepository notificationRepository,
            NotificationConverter notificationConverter,
            JwtUtil jwtUtil
    ) {
        this.notificationRepository = notificationRepository;
        this.notificationConverter = notificationConverter;
        this.jwtUtil = jwtUtil;
    }

    public List<Notification> getUnreadNotificationsByUserToken(
            String token
    ) {
        Long userId = getUserIdFromToken(token);

        List<NotificationEntity> notificationEntityList = notificationRepository.getUnreadNotificationsByUserId(userId);

        return notificationEntityList.stream()
                .map(notificationConverter::toDomain)
                .collect(Collectors.toList());
    }

    @Transactional
    public void markNotificationsAsRead(
            String token,
            List<Long> idOfReadNotifications
    ) {
        Long userId = getUserIdFromToken(token);

        notificationRepository.markNotificationsAsRead(userId, idOfReadNotifications);
    }

    @Transactional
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

    public Long getUserIdFromToken(String token) {

        jwtUtil.validateToken(token);

        return jwtUtil.getIdFromToken(token);
    }

}
