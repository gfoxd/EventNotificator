package com.EventNotificator.EventNotificator.EventChanges;

import org.springframework.stereotype.Component;

@Component
public class EventChangesMessageConverter {

    public EventChangesMessageEntity toEntity(EventChangesMessage message) {
        EventChangesMessageEntity entity = new EventChangesMessageEntity();
        entity.setId(message.getId());
        entity.setEventId(message.getEventId());
        entity.setChangedByUserId(message.getChangedByUserId());
        entity.setOwnerId(message.getOwnerId());

        if (message.getName() != null) {
            entity.setNameOldValue(message.getName().getOldValue());
            entity.setNameNewValue(message.getName().getNewValue());
        }

        if (message.getMaxPlaces() != null) {
            entity.setMaxPlacesOldValue(message.getMaxPlaces().getOldValue());
            entity.setMaxPlacesNewValue(message.getMaxPlaces().getNewValue());
        }

        if (message.getDate() != null) {
            entity.setDateOldValue(message.getDate().getOldValue());
            entity.setDateNewValue(message.getDate().getNewValue());
        }

        if (message.getCost() != null) {
            entity.setCostOldValue(message.getCost().getOldValue());
            entity.setCostNewValue(message.getCost().getNewValue());
        }

        if (message.getDuration() != null) {
            entity.setDurationOldValue(message.getDuration().getOldValue());
            entity.setDurationNewValue(message.getDuration().getNewValue());
        }

        if (message.getLocationId() != null) {
            entity.setLocationIdOldValue(message.getLocationId().getOldValue());
            entity.setLocationIdNewValue(message.getLocationId().getNewValue());
        }

        if (message.getStatus() != null) {
            entity.setStatusOldValue(message.getStatus().getOldValue());
            entity.setStatusNewValue(message.getStatus().getNewValue());
        }

        entity.setRegisteredUserIds(message.getRegisteredUserIds());

        return entity;
    }

    public EventChangesMessage toDomain(EventChangesMessageEntity entity) {
        EventChangesMessage message = new EventChangesMessage();
        message.setId(entity.getId());
        message.setEventId(entity.getEventId());
        message.setChangedByUserId(entity.getChangedByUserId());
        message.setOwnerId(entity.getOwnerId());

        if (entity.getNameOldValue() != null || entity.getNameNewValue() != null) {
            message.setName(new FieldChange<>(entity.getNameOldValue(), entity.getNameNewValue()));
        }

        if (entity.getMaxPlacesOldValue() != null || entity.getMaxPlacesNewValue() != null) {
            message.setMaxPlaces(new FieldChange<>(entity.getMaxPlacesOldValue(), entity.getMaxPlacesNewValue()));
        }

        if (entity.getDateOldValue() != null || entity.getDateNewValue() != null) {
            message.setDate(new FieldChange<>(entity.getDateOldValue(), entity.getDateNewValue()));
        }

        if (entity.getCostOldValue() != null || entity.getCostNewValue() != null) {
            message.setCost(new FieldChange<>(entity.getCostOldValue(), entity.getCostNewValue()));
        }

        if (entity.getDurationOldValue() != null || entity.getDurationNewValue() != null) {
            message.setDuration(new FieldChange<>(entity.getDurationOldValue(), entity.getDurationNewValue()));
        }

        if (entity.getLocationIdOldValue() != null || entity.getLocationIdNewValue() != null) {
            message.setLocationId(new FieldChange<>(entity.getLocationIdOldValue(), entity.getLocationIdNewValue()));
        }

        if (entity.getStatusOldValue() != null || entity.getStatusNewValue() != null) {
            message.setStatus(new FieldChange<>(entity.getStatusOldValue(), entity.getStatusNewValue()));
        }

        message.setRegisteredUserIds(entity.getRegisteredUserIds());

        return message;
    }

    public EventChangesMessageDto toDto(EventChangesMessage domain) {
        return new EventChangesMessageDto(
                domain.getId(),
                domain.getEventId(),
                domain.getChangedByUserId(),
                domain.getOwnerId(),
                domain.getName(),
                domain.getMaxPlaces(),
                domain.getDate(),
                domain.getCost(),
                domain.getDuration(),
                domain.getLocationId(),
                domain.getStatus(),
                domain.getRegisteredUserIds()
        );
    }

    public EventChangesMessage toDomain(EventChangesMessageDto dto) {
        EventChangesMessage domain = new EventChangesMessage();
        domain.setId(dto.id());
        domain.setEventId(dto.eventId());
        domain.setChangedByUserId(dto.changedByUserId());
        domain.setOwnerId(dto.ownerId());
        domain.setName(dto.name());
        domain.setMaxPlaces(dto.maxPlaces());
        domain.setDate(dto.date());
        domain.setCost(dto.cost());
        domain.setDuration(dto.duration());
        domain.setLocationId(dto.locationId());
        domain.setStatus(dto.status());
        domain.setRegisteredUserIds(dto.RegisteredUserIds());
        return domain;
    }

}
