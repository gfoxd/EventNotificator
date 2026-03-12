package com.EventNotificator.EventNotificator.EventChamges;

import java.time.OffsetDateTime;
import java.util.List;

public class EventChangesMessage {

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

    private List<Long> RegisteredUserIds;

}
