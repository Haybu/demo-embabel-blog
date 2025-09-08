package io.agilehandy.embabel.agent;

import com.embabel.agent.api.annotation.AchievesGoal;
import com.embabel.agent.api.annotation.Action;
import com.embabel.agent.api.annotation.Agent;
import com.embabel.agent.api.common.OperationContext;
import com.embabel.agent.domain.io.UserInput;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

@Agent(name="TripAgent", description = "Trip Planning AI Agent")
public record TripAgent(TripConfig tripConfig) {

    @Action(description = "To review and extract relevant information to plan a travel trip")
    public FlightRequest review(UserInput input, OperationContext context) {
        return context.ai()
                .withLlm(tripConfig.flightReviewerLlm())
                .withPromptElements(tripConfig.flightReviewer())
                .createObject(input.getContent(), FlightRequest.class);
    }

    @Action(description = "To search for a flight detail",
            toolGroups = {"amadeus-mcp"})
    public Flight flight(FlightRequest request, OperationContext context) {
        return context.ai()
                .withLlm(tripConfig.flightPlannerLlm())
                .withPromptElements(request, tripConfig.flightPlanner())
                .createObject("""
                        You have access to all available amadeus through tools.
                        Use the information below to Search for flights.
                        origin: %s
                        destination: %s
                        round trip: %s
                        departure date and time: %s
                        return date and time: %s
                        number of travelers: %s
                        """.formatted(request.origin(), request.destination(), request.isRoundTrip()
                                , request.travelDate(), request.returnDate(), request.numberOfTravelers())
                        , Flight.class);
    }

    @Action(description = "To search for a hotel detail",
            toolGroups = {"amadeus-mcp"})
    public Hotel hotel(FlightRequest request, Flight flight, OperationContext context) {
        if (!request.isRoundTrip())
            return null;
        // Calculate the difference in days
        long numberOfDays = ChronoUnit.DAYS.between(request.returnDate(), request.travelDate());
        // checking in and out dates
        LocalDate checkingInDate =
                flight.segments().stream().filter(f -> f.destination().equalsIgnoreCase(request.destination()))
                        .findFirst().get().arrivalDate();
        LocalDate checkingOutDate =
                flight.segments().stream().filter(f -> f.origin().equalsIgnoreCase(request.destination()))
                        .findFirst().get().departureDate();
        return context.ai()
                .withLlm(tripConfig.hotelPlannerLlm())
                .withPromptElements(request, tripConfig.flightPlanner())
                .createObject("""
                        You have access to all available amadeus through tools.
                        Use the information below to Search for a most near by and affordable hotel with
                        a rating of at least 4 stars.
                        city or airport code: %s
                        checking in date: %s
                        checking out date: %s
                        number of guests: %s
                        """.formatted(request.destination(), checkingInDate, checkingOutDate, numberOfDays)
                        , Hotel.class);
    }

    @AchievesGoal(description = """
        Plan a trip of flights and a hotel based on specified origin and destination 
        locations on certain dates
        """)
    @Action
    public Trip trip(Flight flight, Hotel hotel) {
        return new Trip(flight, hotel);
    }

}
