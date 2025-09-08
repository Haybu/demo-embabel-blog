package io.agilehandy.embabel.agent;

import com.embabel.common.ai.prompt.PromptContributor;
import com.fasterxml.jackson.annotation.JsonClassDescription;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonPropertyDescription;
import org.jetbrains.annotations.NotNull;

import java.time.LocalDate;

@JsonClassDescription("Hotel Reservation")
public record Hotel(
        @JsonPropertyDescription("Hotel name")
        String name,
        @JsonPropertyDescription("Hotel address")
        String address,
        @JsonFormat(pattern = "yyyy-MM-dd")
        @JsonPropertyDescription("Hotel checking in date")
        LocalDate checkingInDate,
        @JsonFormat(pattern = "yyyy-MM-dd")
        @JsonPropertyDescription("Hotel checking out date")
        LocalDate checkingOutDate,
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
                + "\nChecking in date and time: " + checkingInDate
                + "\nChecking out date and time: " + checkingOutDate
                + "\nNumber of nights: " + numberOfNights
                + "\nRate per night: " + ratePerNight;
    }
}
