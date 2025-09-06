package io.agilehandy.embabel.agent;

import com.embabel.common.ai.prompt.PromptContributor;
import com.fasterxml.jackson.annotation.JsonClassDescription;
import com.fasterxml.jackson.annotation.JsonPropertyDescription;
import org.jetbrains.annotations.NotNull;

import java.time.LocalDateTime;

@JsonClassDescription("Flight Segment legs")
public record FlightLeg(
        @JsonPropertyDescription("Airline")
        String airline,
        @JsonPropertyDescription("Origin Airport Code")
        String origin,
        @JsonPropertyDescription("Destination Airport Code")
        String destination,
        @JsonPropertyDescription("Departure date and time")
        LocalDateTime departureDateTime,
        @JsonPropertyDescription("Return date and time")
        LocalDateTime arrivalDateTime,
        @JsonPropertyDescription("Flight segment leg Cost")
        Double cost
) implements PromptContributor {
    @NotNull
    @Override
    public String contribution() {
        return "Flight segment leg Information:\nAirline: " + airline
                + "\nOrigin airport code: " + origin
                + "\nDestination airport code: " + destination
                + "\nDeparture date and time: " + departureDateTime
                + "\nArrival date and time: " + arrivalDateTime
                + "\nCost: " + cost;
    }
}