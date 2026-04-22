package ru.javahomework.simpleutilsapi.service;

import ru.javahomework.simpleutilsapi.model.DayResponse;
import ru.javahomework.simpleutilsapi.model.QuoteResponse;
import ru.javahomework.simpleutilsapi.model.RandomResponse;

public interface UtilsService {

    DayResponse getDay();
    RandomResponse getRandomNumber();
    QuoteResponse getQuote();
}