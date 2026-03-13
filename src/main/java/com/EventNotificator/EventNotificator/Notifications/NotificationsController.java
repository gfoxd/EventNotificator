package com.EventNotificator.EventNotificator.Notifications;

import com.EventNotificator.EventNotificator.EventChanges.EventChangesMessage;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;

@Controller
@RequestMapping("/notifications")
public class NotificationsController {

    private final Logger log = LoggerFactory.getLogger(NotificationsController.class);

    private final NotificationsService notificationsService;

    public NotificationsController(
            NotificationsService notificationsService
    ) {
        this.notificationsService = notificationsService;
    }

    @GetMapping
    public ResponseEntity< List<EventChangesMessage> > getUnreadNotificationsByUserToken(
            @RequestHeader(name = "Authorization") String token
    ) {
        log.info("NotificationsController request to get unread notifications");

        token = token.substring(7).trim();

        List<EventChangesMessage> eventChangesMessageList = notificationsService.getUnreadNotificationsByUserToken(
                token
        );

        return ResponseEntity
                .status(HttpStatus.OK)
                .body(eventChangesMessageList);
    }

    @PostMapping
    public ResponseEntity markNotificationsAsRead(
            @RequestHeader(name = "Authorization") String token,
            List<Long> idOfReadNotifications
    ) {
        log.info("NotificationsController request to mark notifications as read");

        token = token.substring(7).trim();

        notificationsService.markNotificationsAsRead(
                token,
                idOfReadNotifications
                );

        return ResponseEntity
                .status(HttpStatus.NO_CONTENT)
                .build();
    }

}
