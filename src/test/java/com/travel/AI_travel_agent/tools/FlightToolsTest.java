package com.travel.AI_travel_agent.tools;

import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.assertTrue;

class FlightToolsTest {

    private final FlightTools tools = new FlightTools();

    @Test
    void findsFlightsForAFutureDate() {
        String date = LocalDate.now().plusDays(30).toString();

        String result = tools.searchFlight("Delhi", "Goa", date);

        assertTrue(result.contains("IndiGo"));
        assertTrue(result.contains(date));
    }

    @Test
    void rejectsAPastDate() {
        String date = LocalDate.now().minusDays(5).toString();

        assertTrue(tools.searchFlight("Delhi", "Goa", date).contains("past"));
    }
}