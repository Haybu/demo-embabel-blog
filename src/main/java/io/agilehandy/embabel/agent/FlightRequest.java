package io.agilehandy.embabel.agent;

import com.embabel.common.ai.prompt.PromptContributor;
import com.fasterxml.jackson.annotation.JsonClassDescription;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonPropertyDescription;
import org.jetbrains.annotations.NotNull;

import java.time.LocalDate;

@JsonClassDescription("Trip Flight Request")
public record FlightRequest(
        @JsonPropertyDescription("Origin city or airport code")
        String origin,
        @JsonPropertyDescription("Destination city or airport destination")
        String destination,
        @JsonFormat(pattern = "yyyy-MM-dd")
        @JsonPropertyDescription("Travel departure date")
        LocalDate departureDate,
        @JsonFormat(pattern = "yyyy-MM-dd")
        @JsonPropertyDescription("Travel return date")
        LocalDate returnDate,
        @JsonPropertyDescription("whether the travel is round trip or one way")
        Boolean isRoundTrip,
        @JsonPropertyDescription("Number of adults")
        int numberOfAdults,
        @JsonPropertyDescription("Maximum number of travelers")
        int maxNumberOfTravelers
) implements PromptContributor  {

    @NotNull
    @Override
    public String contribution() {
       return "Flight request: \nOrigin City or airport code: " + origin
                + "\nDestination City or airport code: " + destination
               + "\nNumber of adults: " + numberOfAdults
                + "\nmaximum number of travelers: " + maxNumberOfTravelers
                + "\nTravel departure date: " + departureDate
               + "\nTravel return date: " + returnDate
               + "\nWhether the trip is round trip: " + isRoundTrip
               ;

    }
}
