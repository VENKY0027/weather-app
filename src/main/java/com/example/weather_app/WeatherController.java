package com.example.weather_app;

import com.example.weather_app.service.WeatherService;
import com.fasterxml.jackson.databind.JsonNode;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.ArrayList;
import java.util.List;

@Controller
public class WeatherController {

    private final WeatherService service;

    public WeatherController(WeatherService service) {
        this.service = service;
    }

    @GetMapping("/")
    public String home() {
        return "index";
    }

    @GetMapping("/weather")
    public String getWeather(@RequestParam String city, Model model) {

        // current weather
        JsonNode data = service.getWeather(city);

        if (data == null || data.get("main") == null) {
            model.addAttribute("city", city);
            model.addAttribute("error", "City not found or API error.");
            return "weather";
        }

        model.addAttribute("city", city);
        model.addAttribute("temp", data.get("main").get("temp").asDouble());
        model.addAttribute("humidity", data.get("main").get("humidity").asInt());

        // 5-day forecast
        JsonNode forecastData = service.getForecast(city);
        List<ForecastEntry> forecastList = new ArrayList<>();

        if (forecastData != null && forecastData.has("list")) {
            JsonNode list = forecastData.get("list");

            // API gives data every 3 hours; take one point per day (~every 8*3 = 24h)
            for (int i = 0; i < list.size() && forecastList.size() < 5; i += 8) {
                JsonNode entry = list.get(i);
                String dateTime = entry.get("dt_txt").asText();
                double fTemp = entry.get("main").get("temp").asDouble();
                int fHumidity = entry.get("main").get("humidity").asInt();

                forecastList.add(new ForecastEntry(dateTime, fTemp, fHumidity));
            }
        }

        model.addAttribute("forecast", forecastList);

        return "weather";
    }
}
