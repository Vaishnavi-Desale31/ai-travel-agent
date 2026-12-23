package com.travel.AI_travel_agent.tools;

import org.springframework.ai.tool.annotation.Tool;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

import java.util.List;
import java.util.Map;

@Component
public class WeatherTools {

    // Latitude and longitude of the cities we support
    private final Map<String, String> cities = Map.of(
            "goa", "lat=15.50&lon=73.83",
            "mumbai", "lat=19.08&lon=72.88",
            "delhi", "lat=28.61&lon=77.21");

    private final RestClient restClient = RestClient.create();

    @Value("${openweather.api-key:}")
    private String apiKey;

    @Tool(
            name = "getForecast",
            description = "Get the weather forecast for Goa, Mumbai or Delhi. date is yyyy-MM-dd, within the next 4 days."
    )
    public String getForecast(String city, String date) {
        String location = cities.get(city.toLowerCase());
        if (location == null) {
            return "Weather is available only for Goa, Mumbai and Delhi.";
        }

        Map<?, ?> response = restClient.get()
                .uri("https://api.openweathermap.org/data/2.5/forecast?" + location
                        + "&units=metric&appid=" + apiKey)
                .retrieve()
                .body(Map.class);

        // The API gives one entry every 3 hours; convert each to Indian time
        String result = ((List<?>) response.get("list")).stream()
                .map(item -> (Map<?, ?>) item)
                .map(item -> java.time.Instant.ofEpochSecond(((Number) item.get("dt")).longValue())
                        .atZone(java.time.ZoneId.of("Asia/Kolkata"))
                        .format(java.time.format.DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm"))
                        + " IST: " + ((Map<?, ?>) item.get("main")).get("temp") + " C, "
                        + ((Map<?, ?>) ((List<?>) item.get("weather")).get(0)).get("description"))
                .filter(line -> line.startsWith(date))
                .reduce("", (all, line) -> all + line + "\n");

        return result.isEmpty()
                ? "No forecast is available for that date."
                : "REAL live forecast from OpenWeatherMap (not sample data):\n" + result;
    }
}