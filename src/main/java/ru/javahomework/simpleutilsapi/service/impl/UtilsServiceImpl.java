package ru.javahomework.simpleutilsapi.service.impl;

import org.springframework.stereotype.Service;
import ru.javahomework.simpleutilsapi.model.DayResponse;
import ru.javahomework.simpleutilsapi.model.QuoteResponse;
import ru.javahomework.simpleutilsapi.model.RandomResponse;
import ru.javahomework.simpleutilsapi.service.UtilsService;

import java.time.LocalDate;
import java.util.List;
import java.util.random.RandomGenerator;

@Service
public class UtilsServiceImpl implements UtilsService {

    private static final List<String> QUOTES = List.of(
            "Лучший код — тот, который не нужно писать.",
            "Прежде чем оптимизировать, убедись, что код работает.",
            "Простота — высшая форма сложности."
    );

    private final RandomGenerator random = RandomGenerator.getDefault();

    @Override
    public DayResponse getDay() {
        String day = LocalDate.now().getDayOfWeek().name();
        return new DayResponse(day);
    }

    @Override
    public RandomResponse getRandomNumber() {
        int number = random.nextInt(1, 101);
        return new RandomResponse(number);
    }

    @Override
    public QuoteResponse getQuote() {
        String quote = QUOTES.get(random.nextInt(QUOTES.size()));
        return new QuoteResponse(quote);
    }
}