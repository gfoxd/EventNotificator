package com.EventNotificator.EventNotificator.Notifications.SchedulerForDeleteOldNotifications;

import com.EventNotificator.EventNotificator.Notifications.NotificationsService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.annotation.Configuration;
import org.springframework.scheduling.annotation.EnableScheduling;
import org.springframework.scheduling.annotation.Scheduled;

@Configuration
@EnableScheduling
public class SchedulerConfig {

    private final Logger log = LoggerFactory.getLogger(SchedulerConfig.class);

    private final NotificationsService notificationsService;

    public SchedulerConfig(
            NotificationsService notificationsService
    ) {
        this.notificationsService = notificationsService;
    }

    @Scheduled(fixedRate = 600_000)
    public void scheduled() {
        log.info("Scheduler request delete notifications older week");

        notificationsService.deleteOldNotifications();
    }

}
