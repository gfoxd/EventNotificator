package com.EventNotificator.EventNotificator.Exeptions;

import jakarta.persistence.EntityNotFoundException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

@ControllerAdvice
public class GlobalExceptionHandler {

    Logger logger = LoggerFactory.getLogger(GlobalExceptionHandler.class);

    @ExceptionHandler(EntityNotFoundException.class)
    public ResponseEntity<ServerErrorDto> handleEntityNotFoundException(
            EntityNotFoundException e
    ) {
        logger.error("Got exception: " + e.getMessage());

        var errorDto = new ServerErrorDto(
                "Сущность не найдена",
                e.getMessage(),
                LocalDateTime.now());

        return ResponseEntity
                .status(HttpStatus.NOT_FOUND)
                .body(errorDto);
    }

    @ExceptionHandler
    public ResponseEntity<ServerErrorDto> handleGenerisException(
            Exception e
    ){
        logger.error("Got exception: " + e.getMessage());

        var errorDto = new ServerErrorDto(
                "Внутренняя ошибка сервера",
                e.getMessage(),
                LocalDateTime.now());

        return ResponseEntity
                .status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(errorDto);
    }

    @ExceptionHandler(InsufficientRightsException.class)
    public ResponseEntity<ServerErrorDto> handleInsufficientRightsException(
            InsufficientRightsException e
    ) {
        logger.error("Got exception: " + e.getMessage());

        var errorDto = new ServerErrorDto(
                "недостаточно прав",
                "запрос должен исходить от владельца или админа",
                LocalDateTime.now()
        );

        return ResponseEntity
                .status(HttpStatus.BAD_REQUEST)
                .body(errorDto);
    }

    @ExceptionHandler(DeserializationException.class)
    public ResponseEntity<ServerErrorDto> handleDeserializationException(
            DeserializationException e
    ) {
        logger.error("Got exception: " + e.getMessage());

        var errorDto = new ServerErrorDto(
                "Ошибка десериализации",
                "Десериализации не удалась, проверьте передаваемую сущность",
                LocalDateTime.now()
        );

        return ResponseEntity
                .status(HttpStatus.BAD_REQUEST)
                .body(errorDto);
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ServerErrorDto> handleValidationExceptions(
            MethodArgumentNotValidException ex
    ) {
        logger.error("Validation error: " + ex.getMessage());

        StringBuilder errorMessage = new StringBuilder();
        ex.getBindingResult().getFieldErrors().forEach(error ->
                errorMessage.append(error.getField()).append(": ").append(error.getDefaultMessage()).append("; ")
        );

        var errorDto = new ServerErrorDto(
                "Ошибка валидации",
                errorMessage.toString(),
                LocalDateTime.now()
        );

        return ResponseEntity
                .status(HttpStatus.BAD_REQUEST)
                .body(errorDto);
    }

}
