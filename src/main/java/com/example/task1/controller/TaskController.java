package com.example.task1.controller;

import java.util.List;

import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * REST-контроллер с двумя GET-эндпоинтами разного назначения:
 * {@code /api/text} возвращает текст, {@code /api/numbers} — числа.
 */
@RestController
@RequestMapping("/api")
public class TaskController {

    @GetMapping(value = "/text", produces = MediaType.TEXT_PLAIN_VALUE)
    public String text() {
        return "Hello from Spring Boot!";
    }

    @GetMapping("/numbers")
    public List<Integer> numbers() {
        return List.of(1, 2, 3, 4, 5);
    }
}
