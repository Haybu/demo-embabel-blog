package io.agilehandy.embabel.agent;

import com.embabel.common.ai.prompt.PromptContributor;
import com.fasterxml.jackson.annotation.JsonClassDescription;
import com.fasterxml.jackson.annotation.JsonPropertyDescription;
import org.jetbrains.annotations.NotNull;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@JsonClassDescription("Trip Flight Request")
public record FlightRequest(
        @JsonPropertyDescription("Origin city or airport code")
        String origin,
        @JsonPropertyDescription("Destination city or airport destination")
        String destination,
        @JsonPropertyDescription("Travel departure date and time")
        LocalDateTime travelDateTime,
        @JsonPropertyDescription("Travel return date and time")
        LocalDateTime returnDateTime,
        @JsonPropertyDescription("whether the travel is round trip or one way")
        Boolean isRoundTrip,
        @JsonPropertyDescription("Number of travelers")
        int numberOfTravelers
) implements PromptContributor  {

    @NotNull
    @Override
    public String contribution() {
       return "Flight request: \nOrigin City or airport code: " + origin
                + "\nDestination City or airport code: " + destination
                + "\nNumber of travelers: " + numberOfTravelers
                + "\nTravel date amd time: " + travelDateTime
               + "\nReturn date amd time: " + returnDateTime
               + "\nWhether the trip is round trip: " + isRoundTrip
               ;

    }
}
