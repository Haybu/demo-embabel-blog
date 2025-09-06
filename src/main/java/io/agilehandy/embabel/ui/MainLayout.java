package io.agilehandy.embabel.ui;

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

@PageTitle("Trip Planner Portal")
@Route(value = "")
public class MainLayout extends VerticalLayout {

    PromptForm form;
    TextArea response = new TextArea("Trip Plan:");

    public MainLayout(AgentService agentService) {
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
        // TODO
    }

    public void resetForm(PromptForm.ResetEvent event) {
        // TODO
    }

}
