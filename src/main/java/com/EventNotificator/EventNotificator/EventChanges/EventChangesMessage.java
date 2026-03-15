package com.EventNotificator.EventNotificator.EventChanges;

import java.time.OffsetDateTime;
import java.util.List;

public class EventChangesMessage {
    private Long id;
    private Long eventId;
    private Long changedByUserId;
    private Long ownerId;
    private FieldChange<String> name;
    private FieldChange<Integer> maxPlaces;
    private FieldChange<OffsetDateTime> date;
    private FieldChange<Integer> cost;
    private FieldChange<Integer> duration;
    private FieldChange<Long> locationId;
    private FieldChange<EventStatus> status;
    private List<Long> registeredUserIds;

    public EventChangesMessage() {
    }

    public EventChangesMessage(
            Long id, Long eventId, Long changedByUserId, Long ownerId,
            FieldChange<String> name, FieldChange<Integer> maxPlaces,
            FieldChange<OffsetDateTime> date, FieldChange<Integer> cost,
            FieldChange<Integer> duration, FieldChange<Long> locationId,
            FieldChange<EventStatus> status, List<Long> registeredUserIds
    ) {
        this.id = id;
        this.eventId = eventId;
        this.changedByUserId = changedByUserId;
        this.ownerId = ownerId;
        this.name = name;
        this.maxPlaces = maxPlaces;
        this.date = date;
        this.cost = cost;
        this.duration = duration;
        this.locationId = locationId;
        this.status = status;
        this.registeredUserIds = registeredUserIds;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getEventId() {
        return eventId;
    }

    public void setEventId(Long eventId) {
        this.eventId = eventId;
    }

    public Long getChangedByUserId() {
        return changedByUserId;
    }

    public void setChangedByUserId(Long changedByUserId) {
        this.changedByUserId = changedByUserId;
    }

    public Long getOwnerId() {
        return ownerId;
    }

    public void setOwnerId(Long ownerId) {
        this.ownerId = ownerId;
    }

    public FieldChange<String> getName() {
        return name;
    }

    public void setName(FieldChange<String> name) {
        this.name = name;
    }

    public FieldChange<Integer> getMaxPlaces() {
        return maxPlaces;
    }

    public void setMaxPlaces(FieldChange<Integer> maxPlaces) {
        this.maxPlaces = maxPlaces;
    }

    public FieldChange<OffsetDateTime> getDate() {
        return date;
    }

    public void setDate(FieldChange<OffsetDateTime> date) {
        this.date = date;
    }

    public FieldChange<Integer> getCost() {
        return cost;
    }

    public void setCost(FieldChange<Integer> cost) {
        this.cost = cost;
    }

    public FieldChange<Integer> getDuration() {
        return duration;
    }

    public void setDuration(FieldChange<Integer> duration) {
        this.duration = duration;
    }

    public FieldChange<Long> getLocationId() {
        return locationId;
    }

    public void setLocationId(FieldChange<Long> locationId) {
        this.locationId = locationId;
    }

    public FieldChange<EventStatus> getStatus() {
        return status;
    }

    public void setStatus(FieldChange<EventStatus> status) {
        this.status = status;
    }

    public List<Long> getRegisteredUserIds() {
        return registeredUserIds;
    }

    public void setRegisteredUserIds(List<Long> registeredUserIds) {
        this.registeredUserIds = registeredUserIds;
    }

    @Override
    public String toString() {
        return "EventChangesMessage{" +
                "id=" + id +
                ", eventId=" + eventId +
                ", changedByUserId=" + changedByUserId +
                ", ownerId=" + ownerId +
                ", name=" + name +
                ", maxPlaces=" + maxPlaces +
                ", date=" + date +
                ", cost=" + cost +
                ", duration=" + duration +
                ", locationId=" + locationId +
                ", status=" + status +
                ", registeredUserIds=" + registeredUserIds +
                '}';
    }

    public static Builder builder() {
        return new Builder();
    }

    public static class Builder {
        private Long id;
        private Long eventId;
        private Long changedByUserId;
        private Long ownerId;
        private FieldChange<String> name;
        private FieldChange<Integer> maxPlaces;
        private FieldChange<OffsetDateTime> date;
        private FieldChange<Integer> cost;
        private FieldChange<Integer> duration;
        private FieldChange<Long> locationId;
        private FieldChange<EventStatus> status;
        private List<Long> registeredUserIds;

        public Builder id(Long id) {
            this.id = id;
            return this;
        }

        public Builder eventId(Long eventId) {
            this.eventId = eventId;
            return this;
        }

        public Builder changedByUserId(Long changedByUserId) {
            this.changedByUserId = changedByUserId;
            return this;
        }

        public Builder ownerId(Long ownerId) {
            this.ownerId = ownerId;
            return this;
        }

        public Builder name(FieldChange<String> name) {
            this.name = name;
            return this;
        }

        public Builder maxPlaces(FieldChange<Integer> maxPlaces) {
            this.maxPlaces = maxPlaces;
            return this;
        }

        public Builder date(FieldChange<OffsetDateTime> date) {
            this.date = date;
            return this;
        }

        public Builder cost(FieldChange<Integer> cost) {
            this.cost = cost;
            return this;
        }

        public Builder duration(FieldChange<Integer> duration) {
            this.duration = duration;
            return this;
        }

        public Builder locationId(FieldChange<Long> locationId) {
            this.locationId = locationId;
            return this;
        }

        public Builder status(FieldChange<EventStatus> status) {
            this.status = status;
            return this;
        }

        public Builder registeredUserIds(List<Long> registeredUserIds) {
            this.registeredUserIds = registeredUserIds;
            return this;
        }

        public EventChangesMessage build() {
            return new EventChangesMessage(id, eventId, changedByUserId, ownerId, name, maxPlaces, date, cost, duration, locationId, status, registeredUserIds);
        }
    }
}
