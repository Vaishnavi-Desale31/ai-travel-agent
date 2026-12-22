package com.travel.AI_travel_agent.tools;

import org.springframework.ai.tool.annotation.Tool;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

import java.util.Map;

@Component
public class WeatherTools {

    // Latitude and longitude of the cities we support
    private final Map<String, String> cities = Map.of(
            "goa", "latitude=15.50&longitude=73.83",
            "mumbai", "latitude=19.08&longitude=72.88",
            "delhi", "latitude=28.61&longitude=77.21");

    private final RestClient restClient = RestClient.create();

    @Tool(
            name = "getForecast",
            description = "Get the live weather forecast for Goa, Mumbai or Delhi. date is yyyy-MM-dd, from today up to 15 days ahead. Temperatures are in Celsius."
    )
    public String getForecast(String city, String date) {
        String location = cities.get(city.toLowerCase());
        if (location == null) {
            return "Weather is available only for Goa, Mumbai and Delhi.";
        }

        // Free API, no key needed. The model reads the JSON reply.
        return restClient.get()
                .uri("https://api.open-meteo.com/v1/forecast?" + location
                        + "&daily=temperature_2m_max,temperature_2m_min,precipitation_probability_max"
                        + "&timezone=auto&start_date=" + date + "&end_date=" + date)
                .retrieve()
                .body(String.class);
    }
}