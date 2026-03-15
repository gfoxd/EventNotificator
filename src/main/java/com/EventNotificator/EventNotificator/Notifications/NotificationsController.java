package com.EventNotificator.EventNotificator.Notifications;

import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/notifications")
public class NotificationsController {

    private final Logger log = LoggerFactory.getLogger(NotificationsController.class);

    private final NotificationsService notificationsService;
    private final NotificationConverter notificationConverter;

    public NotificationsController(
            NotificationsService notificationsService,
            NotificationConverter notificationConverter
    ) {
        this.notificationsService = notificationsService;
        this.notificationConverter = notificationConverter;
    }

    @GetMapping
    public ResponseEntity< List<NotificationDto> > getUnreadNotificationsByUserToken(
            @RequestHeader(name = "Authorization") String token
    ) {
        log.info("NotificationsController request to get unread notifications");

        token = token.substring(7).trim();

        List<Notification> notificationList = notificationsService.getUnreadNotificationsByUserToken(
                token
        );

        List<NotificationDto> notificationDtoList = notificationList.stream()
                .map(notificationConverter::toDto)
                .collect(Collectors.toList());

        return ResponseEntity
                .status(HttpStatus.OK)
                .body(notificationDtoList);
    }

    @PostMapping
    public ResponseEntity<Void> markNotificationsAsRead(
            @RequestHeader(name = "Authorization") String token,
            @Valid @RequestBody NotificationIdsRequest request
    ) {
        log.info("NotificationsController request to mark notifications as read");

        token = token.substring(7).trim();

        notificationsService.markNotificationsAsRead(token, request.getNotificationIds());

        return ResponseEntity
                .status(HttpStatus.NO_CONTENT)
                .build();
    }

}
