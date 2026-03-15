package com.EventNotificator.EventNotificator.Notifications;

import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.time.OffsetDateTime;

@Repository
public interface NotificationRepository extends JpaRepository<NotificationEntity, Long> {

    @Modifying
    @Transactional
    @Query(
            value = "DELETE FROM notifications WHERE offset_date_time < :oneWeekAgo",
            nativeQuery = true
    )
    void deleteNotificationsOlderThanWeek(OffsetDateTime oneWeekAgo);

}
