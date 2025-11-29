package org.example.services;

import org.json.JSONObject;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class ExchangeService {
    public static String getExchange(String charCode) {
        try {
            String url = "https://www.cbr-xml-daily.ru/daily_json.js";

            HttpClient client = HttpClient.newHttpClient();
            String json = client.send(
                    HttpRequest.newBuilder().uri(URI.create(url)).GET().build(),
                    HttpResponse.BodyHandlers.ofString()
            ).body();

            JSONObject data = new JSONObject(json);
            JSONObject exchangeObject = data.getJSONObject("Valute").getJSONObject(charCode);

            if (exchangeObject != null) {
                double price = exchangeObject.getDouble("Value");
                return "Цена 1 " + charCode + " равна " + price + " рублей";
            } else {
                return "Ошибка для " + charCode;
            }
        } catch (Exception e) {
            return "Введена некорректная валюта: " + charCode;
        }
    }
}
