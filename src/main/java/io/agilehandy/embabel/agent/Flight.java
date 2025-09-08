package io.agilehandy.embabel.agent;

import com.embabel.common.ai.prompt.PromptContributor;
import com.fasterxml.jackson.annotation.JsonClassDescription;
import com.fasterxml.jackson.annotation.JsonPropertyDescription;
import org.jetbrains.annotations.NotNull;

import java.util.List;
import java.util.stream.Collectors;

@JsonClassDescription("Trip Flight Detail")
public record Flight(
        List<FlightSegment>segments,
        @JsonPropertyDescription("Flight total Cost")
        Double totalCost
) implements PromptContributor  {

    @NotNull
    @Override
    public String contribution() {
        String part1 = segments.stream().map(FlightSegment::contribution).collect(Collectors.joining("\n"));
        String part2 = "\nTotal Cost: " + totalCost;
        return part1 +  part2;
    }
}
