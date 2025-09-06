package io.agilehandy.embabel.agent;

import com.embabel.agent.prompt.persona.RoleGoalBackstory;
import com.embabel.common.ai.model.LlmOptions;
import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties("app.trip-planner")
public record TripConfig(LlmOptions flightReviewerLlm
        , LlmOptions flightPlannerLlm
        , LlmOptions hotelPlannerLlm
        , RoleGoalBackstory flightReviewer
        , RoleGoalBackstory flightPlanner
        , RoleGoalBackstory hotelPlanner
) {
}
