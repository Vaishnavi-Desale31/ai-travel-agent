
package com.travel.AI_travel_agent.tools;

import org.springframework.ai.tool.annotation.Tool;
import org.springframework.stereotype.Component;

@Component
public class WeatherTools {

    @Tool(
            name = "getForecast",
            description = "Get weather information for a city and date. Currently returns a placeholder, not live weather data."
    )
    public String getForecast(String city, String date) {

        return "Live weather data is not currently connected for "
                + city + " on " + date
                + ". Please check a reliable weather service "
                + "for the actual forecast.";
    }
}
