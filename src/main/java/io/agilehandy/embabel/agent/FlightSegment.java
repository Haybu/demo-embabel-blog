package io.agilehandy.embabel.agent;

import com.embabel.common.ai.prompt.PromptContributor;
import com.fasterxml.jackson.annotation.JsonClassDescription;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonPropertyDescription;
import org.jetbrains.annotations.NotNull;

import java.time.LocalDate;

@JsonClassDescription("Flight Segment legs")
public record FlightSegment(
        @JsonPropertyDescription("Airline")
        String airline,
        @JsonPropertyDescription("Origin Airport Code")
        String origin,
        @JsonPropertyDescription("Destination Airport Code")
        String destination,
        @JsonFormat(pattern = "yyyy-MM-dd")
        @JsonPropertyDescription("Departure date")
        LocalDate departureDate,
        @JsonFormat(pattern = "yyyy-MM-dd")
        @JsonPropertyDescription("Return date")
        LocalDate arrivalDate,
        @JsonPropertyDescription("Flight segment leg Cost")
        Double cost
) implements PromptContributor {
    @NotNull
    @Override
    public String contribution() {
        return "Flight segment leg Information:\nAirline: " + airline
                + "\nOrigin airport code: " + origin
                + "\nDestination airport code: " + destination
                + "\nDeparture date and time: " + departureDate
                + "\nArrival date and time: " + arrivalDate
                + "\nCost: " + cost;
    }
}