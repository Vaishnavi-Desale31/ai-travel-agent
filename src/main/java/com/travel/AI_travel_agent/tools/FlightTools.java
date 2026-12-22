package com.travel.AI_travel_agent.tools;

import com.travel.AI_travel_agent.model.Flight;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

@Component
public class FlightTools {

    // DEMO DATA ONLY - NOT REAL-TIME FLIGHT AVAILABILITY
    private final List<Flight> flights = List.of(
            new Flight("IndiGo", "Delhi", "Goa", "daily", 4200),
            new Flight("Air India", "Delhi", "Goa", "daily", 5600),
            new Flight("SpiceJet", "Delhi", "Goa", "daily", 3900),
            new Flight("IndiGo", "Delhi", "Mumbai", "daily", 3500),
            new Flight("Air India", "Delhi", "Mumbai", "daily", 4800),
            new Flight("SpiceJet", "Delhi", "Mumbai", "daily", 3200)
    );

    @Tool(
            name = "searchFlight",
            description = "Search sample flights. source and destination are city names only, for example Delhi and Goa. date is yyyy-MM-dd."
    )
    public String searchFlight(String source, String destination, String date) {
        System.out.println("searchFlight: [" + source + "] [" + destination + "] [" + date + "]");

        if (LocalDate.parse(date).isBefore(LocalDate.now())) {
            return "That date is in the past. Ask the user for a future date.";
        }

        // Sample flights run every day, so only the route is filtered.
        List<Flight> found = flights.stream()
                .filter(f -> source.toLowerCase().contains(f.getSource().toLowerCase())
                        && destination.toLowerCase().contains(f.getDestination().toLowerCase()))
                .toList();

        if (found.isEmpty()) {
            return "No sample flights found for this route.";
        }

        return "Sample flights (not live data):\n" + found.stream()
                .map(f -> f.getAirline() + ", " + f.getSource() + " to " + f.getDestination()
                        + ", " + date + ", ₹" + f.getPrice())
                .collect(Collectors.joining("\n"));
    }
}