package com.example.weather_app.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.util.UriComponentsBuilder;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

@Service
public class WeatherService {

    @Value("${weather.api.key}")
    private String apiKey;

    private final RestTemplate restTemplate = new RestTemplate();

    // CURRENT WEATHER (today)
    public JsonNode getWeather(String city) {
        try {
            String url = UriComponentsBuilder.fromHttpUrl(
                    "https://api.openweathermap.org/data/2.5/weather")
                    .queryParam("q", city)
                    .queryParam("appid", apiKey)
                    .queryParam("units", "metric")
                    .toUriString();

            String response = restTemplate.getForObject(url, String.class);
            ObjectMapper mapper = new ObjectMapper();
            return mapper.readTree(response);

        } catch (Exception e) {
            System.out.println("Error fetching weather: " + e.getMessage());
            return null;
        }
    }

    // 5-DAY FORECAST
    public JsonNode getForecast(String city) {
        try {
            String url = UriComponentsBuilder.fromHttpUrl(
                    "https://api.openweathermap.org/data/2.5/forecast")
                    .queryParam("q", city)
                    .queryParam("appid", apiKey)
                    .queryParam("units", "metric")
                    .toUriString();

            String response = restTemplate.getForObject(url, String.class);
            ObjectMapper mapper = new ObjectMapper();
            return mapper.readTree(response);

        } catch (Exception e) {
            System.out.println("Error fetching forecast: " + e.getMessage());
            return null;
        }
    }
}
