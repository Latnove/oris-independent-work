package org.example;

import org.example.services.ExchangeService;
import org.example.services.WeatherService;

public class CommandHandler {
    public String processCommand(String input) {
        String[] parts = input.trim().split("\\s+", 2);
        String command = parts[0].toLowerCase();

        switch (command) {
            case "list":
                return "list, weather <город>, exchange <валюта>, quit";
            case "weather":
                if (parts.length < 2) return "weather <город>";
                return WeatherService.getWeather(parts[1]);
            case "exchange":
                if (parts.length < 2) return "exchange <валюта>";
                return ExchangeService.getExchange(parts[1]);
            case "quit":
                return "До свидания!";
            default:
                return "Неизвестная команда. 'list'";
        }
    }
}

