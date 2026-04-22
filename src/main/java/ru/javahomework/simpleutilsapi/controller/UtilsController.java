package ru.javahomework.simpleutilsapi.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import ru.javahomework.simpleutilsapi.model.DayResponse;
import ru.javahomework.simpleutilsapi.model.QuoteResponse;
import ru.javahomework.simpleutilsapi.model.RandomResponse;
import ru.javahomework.simpleutilsapi.service.UtilsService;

@RestController
@RequestMapping("/api/v1/utils")
public class UtilsController {

    private final UtilsService service;

    public UtilsController(UtilsService service) {
        this.service = service;
    }

    @GetMapping("/day")
    public DayResponse getDay() {
        return service.getDay();
    }

    @GetMapping("/random")
    public RandomResponse getRandom() {
        return service.getRandomNumber();
    }

    @GetMapping("/quote")
    public QuoteResponse getQuote() {
        return service.getQuote();
    }
}