package com.EventNotificator.EventNotificator.EventChanges;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface EventChangesMassageRepository extends JpaRepository<EventChangesMessageEntity, Long> {



}
