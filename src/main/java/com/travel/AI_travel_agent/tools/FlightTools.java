
package com.travel.AI_travel_agent.tools;

import com.travel.AI_travel_agent.model.Flight;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class FlightTools {

    // DEMO DATA ONLY - NOT REAL-TIME FLIGHT AVAILABILITY
    private final List<Flight> flights = List.of(
            new Flight("IndiGo", "Delhi", "Goa", "2026-12-20", 4200),
            new Flight("Air India", "Delhi", "Goa", "2026-12-20", 5600),
            new Flight("SpiceJet", "Delhi", "Goa", "2026-12-20", 3900),
            new Flight("IndiGo", "Delhi", "Mumbai", "2026-12-20", 3500),
            new Flight("Air India", "Delhi", "Mumbai", "2026-12-20", 4800),
            new Flight("SpiceJet", "Delhi", "Mumbai", "2026-12-20", 3200)
    );

    @Tool(
            name = "searchFlight",
            description = "Search sample flights. source and destination are city names only, for example Delhi and Goa. date is yyyy-MM-dd."
    )
    public String searchFlight(String source, String destination, String date) {
        System.out.println("searchFlight: [" + source + "] [" + destination + "] [" + date + "]");

        List<Flight> found = flights.stream()
                .filter(f -> source.toLowerCase().contains(f.getSource().toLowerCase())
                        && destination.toLowerCase().contains(f.getDestination().toLowerCase())
                        && f.getDate().equals(date.trim()))
                .toList();

        if (found.isEmpty()) {
            return "No sample flights found for this route and date.";
        }

        return "Sample flights (not live data):\n" + found.stream()
                .map(f -> f.getAirline() + ", " + f.getSource() + " to " + f.getDestination()
                        + ", " + f.getDate() + ", ₹" + f.getPrice())
                .collect(Collectors.joining("\n"));
    }
}