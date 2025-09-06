package io.agilehandy.embabel.agent;

import com.embabel.agent.domain.library.HasContent;
import com.fasterxml.jackson.annotation.JsonClassDescription;
import com.fasterxml.jackson.annotation.JsonPropertyDescription;
import org.jetbrains.annotations.NotNull;

@JsonClassDescription("Planned trip")
public record Trip(
        @JsonPropertyDescription("Planned flight")
        Flight flight,
        @JsonPropertyDescription("planned hotel")
        Hotel hotel
) implements HasContent {

    @NotNull
    @Override
    public String getContent() {
        return "flight details: "
                + flight.contribution()
                + "\n" + hotel.contribution();
    }
}



