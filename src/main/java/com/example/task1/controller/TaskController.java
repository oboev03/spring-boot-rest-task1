package com.example.task1.controller;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * REST-контроллер с двумя GET-эндпоинтами разного назначения.
 * Оба ответа содержат номер студенческого билета из {@code spring.application.name}.
 */
@RestController
@RequestMapping("/api")
public class TaskController {

    private final String ticketNumber;

    public TaskController(@Value("${spring.application.name}") String ticketNumber) {
        this.ticketNumber = ticketNumber;
    }

    @GetMapping(value = "/text", produces = MediaType.TEXT_PLAIN_VALUE)
    public String text() {
        return "Hello from Spring Boot! Student ticket: " + ticketNumber;
    }

    @GetMapping("/numbers")
    public Map<String, Object> numbers() {
        return Map.of(
                "ticket", ticketNumber,
                "numbers", List.of(1, 2, 3, 4, 5)
        );
    }
}
