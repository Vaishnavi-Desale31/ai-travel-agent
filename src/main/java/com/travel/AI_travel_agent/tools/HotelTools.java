
package com.travel.AI_travel_agent.tools;

import com.travel.AI_travel_agent.model.Hotel;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.stereotype.Component;
import org.springframework.ai.tool.annotation.ToolParam;
import java.util.List;

@Component
public class HotelTools {

    // DEMO DATA ONLY - NOT REAL HOTEL AVAILABILITY
    private final List<Hotel> hotels = List.of(
            new Hotel("Sea Breeze Resort", "Goa", 2200, 4.3),
            new Hotel("Budget Stay Inn", "Goa", 1100, 3.8),
            new Hotel("Palm Grove Villas", "Goa", 3500, 4.7),
            new Hotel("City Center Hotel", "Mumbai", 3000, 4.1),
            new Hotel("Luxury Suites", "Mumbai", 5000, 4.9),
            new Hotel("Heritage Inn", "Mumbai", 2500, 4.0)
    );

    @Tool(
            name = "searchHotel",
            description = "Search demonstration hotel data by city and maximum price per night in INR. Returns sample hotel names, prices and ratings. This is not live availability."
    )
    public String searchHotel(String city,
                              @ToolParam(required = false, description = "Maximum price per night in INR") Integer maxPrice) {

        List<Hotel> filteredHotels = hotels.stream()
                .filter(h ->
                        h.city().equalsIgnoreCase(city)
                                 && (maxPrice == null || h.pricePerNightINR() <= maxPrice))
                .toList();

        if (filteredHotels.isEmpty()) {
            return "No matching demonstration hotels found.";
        }

        StringBuilder result = new StringBuilder(
                "DEMONSTRATION HOTEL DATA - NOT LIVE AVAILABILITY\n");

        for (Hotel hotel : filteredHotels) {
            result.append("Hotel: ")
                    .append(hotel.name())
                    .append(", City: ")
                    .append(hotel.city())
                    .append(", Price per night: ₹")
                    .append(hotel.pricePerNightINR())
                    .append(", Sample Rating: ")
                    .append(hotel.rating())
                    .append("/5\n");
        }

        return result.toString();
    }
}
