package com.EventNotificator.EventNotificator.Util;

import com.EventNotificator.EventNotificator.EventChanges.EventChangesMessage;
import com.EventNotificator.EventNotificator.Exeptions.DeserializationException;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.apache.kafka.common.serialization.Deserializer;

import java.util.Map;

public class CustomJsonDeserializer<T> implements Deserializer<T> {

    private ObjectMapper objectMapper;

    public CustomJsonDeserializer() {}

    @Override
    public void configure(Map<String, ?> configs, boolean isKey) {
        this.objectMapper = new ObjectMapper();
        this.objectMapper.registerModule(new com.fasterxml.jackson.datatype.jsr310.JavaTimeModule());
    }

    @Override
    public T deserialize(String topic, byte[] data) {
        try {
            return objectMapper.readValue(data, (Class<T>) EventChangesMessage.class);
        } catch (Exception e) {
            throw new DeserializationException("Ошибка десериализации JSON");
        }
    }

    @Override
    public void close() {}

}
