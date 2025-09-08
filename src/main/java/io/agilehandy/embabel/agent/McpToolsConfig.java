package io.agilehandy.embabel.agent;

import com.embabel.agent.core.ToolGroupDescription;
import com.embabel.agent.core.ToolGroupPermission;
import com.embabel.agent.tools.mcp.McpToolGroup;
import io.modelcontextprotocol.client.McpSyncClient;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Lazy;
import org.springframework.util.Assert;

import java.util.List;
import java.util.Set;

@Configuration
public class McpToolsConfig {

    private final List<McpSyncClient> mcpSyncClients;

    public McpToolsConfig(@Lazy List<McpSyncClient> mcpSyncClients) {
        Assert.notNull(mcpSyncClients, "McpSyncClients must not be null");
        this.mcpSyncClients = mcpSyncClients;
    }

    @Bean(name = "AmadeusMcpToolsGroup")
    public McpToolGroup mcpAmadeusToolsGroup() {
        return new McpToolGroup(
                ToolGroupDescription.Companion.invoke(
                        "A collection of tools to interact with the Amadeus MCP service",
                        "amadeus-mcp"
                ),
                "Spring",
                "amadeus-mcp",
                Set.of(ToolGroupPermission.HOST_ACCESS),
                mcpSyncClients,
                callback ->
                        callback.getToolDefinition().name().equalsIgnoreCase("FlightsSearch") ||
                                callback.getToolDefinition().name().equalsIgnoreCase("HotelsSearch") ||
                                callback.getToolDefinition().name().equalsIgnoreCase("ListAirports") ||
                                callback.getToolDefinition().name().equalsIgnoreCase("ListCities") ||
                                callback.getToolDefinition().name().equalsIgnoreCase("AirlineLookup") ||
                                callback.getToolDefinition().name().contains("trip") ||
                                callback.getToolDefinition().name().contains("cities") ||
                                callback.getToolDefinition().name().contains("airport") ||
                                callback.getToolDefinition().name().contains("hotel") ||
                                callback.getToolDefinition().name().contains("flight")
        );
    }

}
