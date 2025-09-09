package io.agilehandy.embabel.agent;

import com.embabel.agent.api.annotation.AchievesGoal;
import com.embabel.agent.api.annotation.Action;
import com.embabel.agent.api.annotation.Agent;
import com.embabel.agent.api.annotation.Export;
import com.embabel.agent.api.common.OperationContext;
import com.embabel.agent.domain.io.UserInput;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

@Agent(name="TripAgent", description = "Trip Planning AI Agent")
public class TripAgent {

    private final TripConfig tripConfig;

    private Logger logger = LoggerFactory.getLogger(TripAgent.class);

    public TripAgent(TripConfig tripConfig) {
        this.tripConfig = tripConfig;
    }

    @Action(description = "To review and extract relevant information to plan a travel trip")
    public FlightRequest review(UserInput input, OperationContext context) {
        FlightRequest request = context.ai()
                .withLlm(tripConfig.flightReviewerLlm())
                .withPromptElements(tripConfig.flightReviewer())
                .createObject(input.getContent(), FlightRequest.class);
        logger.info("==> flight request extracted: " + request);
        return request;
    }

    @Action(description = "To search for flights",
            toolGroups = {"amadeus-mcp"})
    public Flight flight(FlightRequest request, OperationContext context) {
        Flight flight = context.ai()
                .withLlm(tripConfig.flightPlannerLlm())
                .withPromptElements(request, tripConfig.flightPlanner())
                .createObject("""
                        You have access to all available amadeus tools.
                        Use the information below to Search for flights.
                        origin: %s
                        destination: %s
                        round trip: %s
                        departure date: %s
                        return date: %s
                        number of adults: %s
                        maximum number of travelers: %s
                        """.formatted(request.origin(), request.destination(), request.isRoundTrip()
                                , request.departureDate(), request.returnDate(), request.numberOfAdults(), request.maxNumberOfTravelers())
                        , Flight.class);
        logger.info("Flight found: " + flight);
        return flight;
    }

    @Action(description = "To search for hotels",
            toolGroups = {"amadeus-mcp"})
    public Hotel hotel(FlightRequest request, Flight flight, OperationContext context) {
        if (!request.isRoundTrip())
            return null;
        // Calculate the difference in days
        long numberOfDays = ChronoUnit.DAYS.between(request.departureDate(), request.returnDate());
        if (numberOfDays < 0) numberOfDays *= -1;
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
                        You have access to all available amadeus tools.
                        Use the information below to Search for a most nearby and affordable hotel with
                        a rating of at least 3 stars.
                        airport code: %s
                        checking in date: %s
                        checking out date: %s
                        total number of guests: %s
                        """.formatted(request.destination(), checkingInDate, checkingOutDate, numberOfDays)
                        , Hotel.class);
    }

    @AchievesGoal(description = """
        Plan a trip by providing information about flights and hotels based on specified origin and destination 
        locations on certain dates.
        """, export = @Export(name = "planTrip", remote = true, startingInputTypes = {UserInput.class}))
    @Action
    public Trip trip(Flight flight, Hotel hotel) {
        return new Trip(flight, hotel);
    }

}
