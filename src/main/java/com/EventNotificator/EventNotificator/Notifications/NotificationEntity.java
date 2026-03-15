package com.EventNotificator.EventNotificator.Notifications;

import com.EventNotificator.EventNotificator.EventChanges.EventChangesMessageEntity;
import jakarta.persistence.*;

import java.time.OffsetDateTime;

@Entity
@Table(name = "notifications")
public class NotificationEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "offsetDateTime")
    private OffsetDateTime offsetDateTime;

    @Column(name = "readed")
    private Boolean readed;

    @Column(name = "userId")
    private Long userId;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "eventChangesMessageId", referencedColumnName = "id")
    private EventChangesMessageEntity eventChangesMessageEntity;

    public NotificationEntity() {
    }

    public NotificationEntity(
            Long id,
            OffsetDateTime offsetDateTime,
            Boolean readed,
            Long userId,
            EventChangesMessageEntity eventChangesMessageEntity
    ) {
        this.id = id;
        this.offsetDateTime = offsetDateTime;
        this.readed = readed;
        this.userId = userId;
        this.eventChangesMessageEntity = eventChangesMessageEntity;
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

    public EventChangesMessageEntity getEventChangesMessageEntity() {
        return eventChangesMessageEntity;
    }

    public void setEventChangesMessageEntity(EventChangesMessageEntity eventChangesMessageEntity) {
        this.eventChangesMessageEntity = eventChangesMessageEntity;
    }

    public Long getEventChangesMessageId() {
        return eventChangesMessageEntity != null ? eventChangesMessageEntity.getId() : null;
    }
}
