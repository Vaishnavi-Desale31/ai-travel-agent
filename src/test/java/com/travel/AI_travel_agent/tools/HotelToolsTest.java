package com.travel.AI_travel_agent.tools;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class HotelToolsTest {

    private final HotelTools tools = new HotelTools();

    @Test
    void filtersByCityAndMaximumPrice() {
        String result = tools.searchHotel("Goa", 2500);

        assertTrue(result.contains("Sea Breeze Resort"));
        assertFalse(result.contains("Palm Grove Villas"));
        assertFalse(result.contains("Mumbai"));
    }
}