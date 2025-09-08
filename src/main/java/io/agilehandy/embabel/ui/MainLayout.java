package io.agilehandy.embabel.ui;

import com.embabel.agent.api.common.autonomy.AgentInvocation;
import com.embabel.agent.core.AgentPlatform;
import com.embabel.agent.domain.io.UserInput;
import com.vaadin.flow.component.Component;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.component.html.H2;
import com.vaadin.flow.component.html.Image;
import com.vaadin.flow.component.orderedlayout.FlexComponent;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.textfield.TextArea;
import com.vaadin.flow.router.PageTitle;
import com.vaadin.flow.router.Route;
import io.agilehandy.embabel.agent.AgentService;
import io.agilehandy.embabel.agent.Trip;

import java.time.Instant;

@PageTitle("Trip Planner Portal")
@Route(value = "")
public class MainLayout extends VerticalLayout {

    PromptForm form;
    TextArea response = new TextArea("Trip Plan:");
    private final AgentPlatform agentPlatform;

    public MainLayout(AgentService agentService, AgentPlatform agentPlatform) {
        this.agentPlatform = agentPlatform;
        this.add(this.getHeader());

        response.setSizeFull();
        response.setWidthFull();
        response.setHeightFull();

        Div mainContent = new Div();
        mainContent.add(this.getForm());
        mainContent.add(response);
        mainContent.setSizeFull();
        mainContent.setHeightFull();
        mainContent.setWidthFull();

        this.add(mainContent);
        this.setSizeFull();
        this.setAlignItems(Alignment.CENTER);
        this.setJustifyContentMode(FlexComponent.JustifyContentMode.START);
    }

    private Component getHeader() {
        var header = new HorizontalLayout();
        Image img = new Image("images/flight_agency_planner.jpg", "Trip Planning");
        img.setWidth("200px");
        header.add(img);
        header.add(new H2("Agentic AI Trip Planner"));
        header.setVerticalComponentAlignment(FlexComponent.Alignment.CENTER);
        header.setJustifyContentMode(FlexComponent.JustifyContentMode.CENTER);
        header.getStyle().set("text-align", "center");
        return header;
    }

    private Component getForm() {
        //form
        form = new PromptForm();
        //form.setWidth("150em");
        //handle events fired by buttons on the form
        form.addListener(PromptForm.PlanEvent.class, this::planTrip);
        form.addListener(PromptForm.ResetEvent.class, this::resetForm);
        form.setWidthFull();
        return form;
    }

    public void planTrip(PromptForm.PlanEvent event) {
        var agentInvocation = AgentInvocation.create(agentPlatform, Trip.class);
        UserInput userInput = new UserInput(event.getUserPrompt().getContent(), Instant.now());
        Trip tripResult = agentInvocation.invoke(userInput);
        String response = tripResult.getContent();
        this.response.setValue(response);
    }

    public void resetForm(PromptForm.ResetEvent event) {
        this.response.setValue(null);
        this.form.reset();
    }

}
