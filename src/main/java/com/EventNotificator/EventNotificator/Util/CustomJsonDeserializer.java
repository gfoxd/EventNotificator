package com.EventNotificator.EventNotificator.Util;

import com.EventNotificator.EventNotificator.EventChanges.EventChangesMessage;
import com.EventNotificator.EventNotificator.Exeptions.DeserializationException;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.apache.kafka.common.serialization.Deserializer;

import java.util.Map;

public class CustomJsonDeserializer implements Deserializer<EventChangesMessage> {

    private ObjectMapper objectMapper;

    @Override
    public void configure(Map<String, ?> configs, boolean isKey) {
        this.objectMapper = new ObjectMapper();
        this.objectMapper.registerModule(new com.fasterxml.jackson.datatype.jsr310.JavaTimeModule());
    }

    @Override
    public EventChangesMessage deserialize(String topic, byte[] data) {
        try {
            return objectMapper.readValue(data, EventChangesMessage.class);
        } catch (Exception e) {
            throw new DeserializationException("Ошибка десериализации JSON: " + e.getMessage());
        }
    }

    @Override
    public void close() {}
}