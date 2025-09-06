package io.agilehandy.embabel.agent;


import com.embabel.agent.api.common.autonomy.AgentInvocation;
import com.embabel.agent.core.*;
import com.embabel.agent.domain.io.UserInput;
import org.springframework.stereotype.Service;

import java.util.Map;

@Service
public record AgentService(AgentPlatform agentPlatform) {

    public void run(String agentName,  String userPrompt) {
        Agent agent = agentPlatform.agents().stream().filter(a -> a.getName().equals(agentName))
                .findFirst().orElseThrow(() -> new RuntimeException("No Agent found with name " + agentName));
        ProcessOptions processOptions = ProcessOptions.builder()
                .verbosity(new Verbosity(true, true, true, true))
                .budget(new Budget(Budget.DEFAULT_COST_LIMIT, Budget.DEFAULT_ACTION_LIMIT, Budget.DEFAULT_TOKEN_LIMIT * 3)) // some choices
                .build();
        AgentProcess process = agentPlatform
                .createAgentProcessFrom(agent, processOptions, new UserInput(userPrompt))
                ;
        agentPlatform.start(process);
    }

    public void run(String agentName) {
        Agent agent = agentPlatform.agents().stream().filter(a -> a.getName().equals(agentName))
                .findFirst().orElseThrow(() -> new RuntimeException("No Agent found with name " + agentName));
        ProcessOptions processOptions = ProcessOptions.builder()
                .verbosity(new Verbosity(true, true, true, true))
                .budget(new Budget(Budget.DEFAULT_COST_LIMIT, Budget.DEFAULT_ACTION_LIMIT, Budget.DEFAULT_TOKEN_LIMIT * 3)) // some choices
                .build();
        AgentProcess process = agentPlatform
                .createAgentProcessFrom(agent, processOptions)
                ;
        agentPlatform.start(process);
    }

    public void invoke(UserInput input) {
        var invocation = AgentInvocation
                .builder(agentPlatform)
                .options(ProcessOptions.builder().verbosity(v -> v.showPrompts(true)).build())
                .build(String.class);
        var response = invocation.invoke(input);
        System.out.println(response);
    }


}
