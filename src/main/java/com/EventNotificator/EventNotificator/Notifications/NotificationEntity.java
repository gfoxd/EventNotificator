package com.EventNotificator.EventNotificator.Notifications;

import jakarta.persistence.*;

import java.time.OffsetDateTime;

@Entity
@Table(name = "notifications")
public class NotificationEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long id;

    @Column(name = "offsetDateTime")
    OffsetDateTime offsetDateTime;

    @Column(name = "readed")
    Boolean readed;

    @Column(name = "userId")
    Long userId;

    @Column(name = "eventChangesMessageId")
    Long eventChangesMessageId;

    public NotificationEntity() {
    }

    public NotificationEntity(
            Long id,
            OffsetDateTime offsetDateTime,
            Boolean readed,
            Long userId,
            Long eventChangesMessageId
    ) {
        this.id = id;
        this.offsetDateTime = offsetDateTime;
        this.readed = readed;
        this.userId = userId;
        this.eventChangesMessageId = eventChangesMessageId;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public OffsetDateTime getOffsetDateTime() {
        return offsetDateTime;
    }

    public void setOffsetDateTime(OffsetDateTime offsetDateTime) {
        this.offsetDateTime = offsetDateTime;
    }

    public Boolean getReaded() {
        return readed;
    }

    public void setReaded(Boolean readed) {
        this.readed = readed;
    }

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public Long getEventChangesMessageId() {
        return eventChangesMessageId;
    }

    public void setEventChangesMessageId(Long eventChangesMessageId) {
        this.eventChangesMessageId = eventChangesMessageId;
    }
}
