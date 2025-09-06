package io.agilehandy.embabel.agent;

import com.embabel.agent.api.annotation.AchievesGoal;
import com.embabel.agent.api.annotation.Action;
import com.embabel.agent.api.annotation.Agent;
import com.embabel.agent.api.common.OperationContext;
import com.embabel.agent.domain.io.UserInput;

import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;

@Agent(name="TripAgent", description = "Trip Planning AI Agent")
public record TripAgent(TripConfig tripConfig) {

    @Action(description = "To review and extract information to plan a travel trip")
    public FlightRequest review(UserInput input, OperationContext context) {
        return context.ai()
                .withLlm(tripConfig.flightReviewerLlm())
                .withPromptElements(tripConfig.flightReviewer())
                .createObject(input.getContent(), FlightRequest.class);
    }

    @Action(description = "To search for a flight detail")
    public Flight flight(FlightRequest request, OperationContext context) {
        return context.ai()
                .withLlm(tripConfig.flightPlannerLlm())
                .withPromptElements(request, tripConfig.flightPlanner())
                .createObject("""
                        Search for flights using amadeus service for a trip with the following details.
                        origin: %s
                        destination: %s
                        round trip: %s
                        departure date and time: %s
                        return date and time: %s
                        number of travelers: %s
                        """.formatted(request.origin(), request.destination(), request.isRoundTrip()
                                , request.travelDateTime(), request.returnDateTime(), request.numberOfTravelers())
                        , Flight.class);
    }

    @Action(description = "To search for a hotel detail")
    public Hotel hotel(FlightRequest request, Flight flight, OperationContext context) {
        if (!request.isRoundTrip())
            return null;
        // Calculate the difference in days
        long numberOfDays = ChronoUnit.DAYS.between(request.returnDateTime(), request.travelDateTime());
        // checking in and out dates
        LocalDateTime checkingInDate =
                flight.legs().stream().filter(f -> f.destination().equalsIgnoreCase(request.destination()))
                        .findFirst().get().arrivalDateTime();
        LocalDateTime checkingOutDate =
                flight.legs().stream().filter(f -> f.origin().equalsIgnoreCase(request.destination()))
                        .findFirst().get().departureDateTime();
        return context.ai()
                .withLlm(tripConfig.hotelPlannerLlm())
                .withPromptElements(request, tripConfig.flightPlanner())
                .createObject("""
                        Given the information below, search for a hotel using amadeus service:
                        city or airport code: %s
                        checking in date: %s
                        checking out date: %s
                        number of guests: %s
                        """.formatted(request.destination(), checkingInDate, checkingOutDate, numberOfDays)
                        , Hotel.class);
    }

    @AchievesGoal(description = "Flight trip plan")
    @Action
    public Trip trip(Flight flight, Hotel hotel) {
        return new Trip(flight, hotel);
    }


}
