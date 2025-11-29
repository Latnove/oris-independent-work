package org.example.services;

import org.json.JSONObject;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class WeatherService {
    private static final String API_KEY = "de0e33285bda6ffce57ee47a6a16abc5";

    public static String getWeather(String city) {
        try {
            String url = "https://api.openweathermap.org/data/2.5/weather?q=" +
                    city + "&appid=" + API_KEY + "&units=metric&lang=ru";

            HttpClient client = HttpClient.newHttpClient();
            String json = client.send(
                    HttpRequest.newBuilder().uri(URI.create(url)).GET().build(),
                    HttpResponse.BodyHandlers.ofString()
            ).body();

            JSONObject data = new JSONObject(json);
            double temp = data.getJSONObject("main").getDouble("temp");

            return "Погода в городе " + city + " равна " + temp + "°C";
        } catch (Exception e) {
            return "Ошибка для " + city;
        }
    }
}
