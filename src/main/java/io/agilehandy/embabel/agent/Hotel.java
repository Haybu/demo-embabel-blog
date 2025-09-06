package io.agilehandy.embabel.agent;

import com.embabel.common.ai.prompt.PromptContributor;
import com.fasterxml.jackson.annotation.JsonClassDescription;
import com.fasterxml.jackson.annotation.JsonPropertyDescription;
import org.jetbrains.annotations.NotNull;

import java.time.LocalDateTime;

@JsonClassDescription("Hotel Reservation")
public record Hotel(
        @JsonPropertyDescription("Hotel name")
        String name,
        @JsonPropertyDescription("Hotel address")
        String address,
        @JsonPropertyDescription("Hotel checking in date and time")
        LocalDateTime checkingInDateTime,
        @JsonPropertyDescription("Hotel checking out date and time")
        LocalDateTime checkingOutDatetime,
        @JsonPropertyDescription("Hotel number of nights reserved")
        Integer numberOfNights,
        @JsonPropertyDescription("Hotel rate per night")
        Double ratePerNight
) implements PromptContributor  {
    @NotNull
    @Override
    public String contribution() {
        return "Hotel Information:\nHotel name: " + name
                + "\nHotel  address: " + address
                + "\nChecking in date and time: " + checkingInDateTime
                + "\nChecking out date and time: " + checkingOutDatetime
                + "\nNumber of nights: " + numberOfNights
                + "\nRate per night: " + ratePerNight;
    }
}
