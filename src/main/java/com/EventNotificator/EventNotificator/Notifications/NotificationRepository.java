package com.EventNotificator.EventNotificator.Notifications;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.OffsetDateTime;
import java.util.List;

@Repository
public interface NotificationRepository extends JpaRepository<NotificationEntity, Long> {

    @Modifying
    @Query("""
        DELETE FROM NotificationEntity n
        WHERE n.offsetDateTime < :oneWeekAgo
    """)
    void deleteNotificationsOlderThanWeek(
            @Param("oneWeekAgo") OffsetDateTime oneWeekAgo
    );

    @Query("""
    SELECT DISTINCT n FROM NotificationEntity n
    JOIN FETCH n.eventChangesMessageEntity ecm
    WHERE n.userId = :userId
    AND n.readed = false
""")
    List<NotificationEntity> getUnreadNotificationsByUserId(
            @Param("userId") Long userId
    );

    @Modifying
    @Query("""
    UPDATE NotificationEntity n
    SET n.readed = true
    WHERE n.userId = :userId
    AND n.id IN :idOfReadNotifications
""")
    void markNotificationsAsRead(
            @Param("userId") Long userId,
            @Param("idOfReadNotifications") List<Long> idOfReadNotifications
    );

}
