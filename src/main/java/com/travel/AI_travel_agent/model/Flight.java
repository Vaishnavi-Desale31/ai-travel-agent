package com.travel.AI_travel_agent.model;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Flight {

    private String airline;
    private String source;
    private String destination;
    private String date;
    private Integer price;
}
