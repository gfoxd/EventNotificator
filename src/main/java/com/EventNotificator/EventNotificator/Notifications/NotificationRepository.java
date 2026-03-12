package com.EventNotificator.EventNotificator.Notifications;

import com.EventNotificator.EventNotificator.EventChamges.EventChangesMessage;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface NotificationRepository extends JpaRepository<EventChangesMessage, Long> {



}
