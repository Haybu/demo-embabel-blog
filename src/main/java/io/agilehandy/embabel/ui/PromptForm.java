package io.agilehandy.embabel.ui;

import com.vaadin.flow.component.ComponentEvent;
import com.vaadin.flow.component.ComponentEventListener;
import com.vaadin.flow.component.Key;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.button.ButtonVariant;
import com.vaadin.flow.component.formlayout.FormLayout;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.textfield.TextArea;
import com.vaadin.flow.data.binder.BeanValidationBinder;
import com.vaadin.flow.data.binder.Binder;
import com.vaadin.flow.data.binder.ValidationException;
import com.vaadin.flow.shared.Registration;
import io.agilehandy.embabel.agent.UserPrompt;

public class PromptForm extends FormLayout {
    TextArea content = new TextArea("Provide your trip plan");
    Button plan = new Button("Plan");
    Button reset = new Button("Reset");
    Binder<UserPrompt> binder = new BeanValidationBinder<>(UserPrompt.class);

    UserPrompt userPrompt;

    public PromptForm() {
        addClassName("customer-form");
        userPrompt = new UserPrompt();
        binder.bindInstanceFields(this);

        add(content, createButtonsLayout());
    }

    private HorizontalLayout createButtonsLayout() {
        plan.addThemeVariants(ButtonVariant.LUMO_PRIMARY);
        reset.addThemeVariants(ButtonVariant.LUMO_TERTIARY);

        plan.addClickShortcut(Key.ENTER);
        reset.addClickShortcut(Key.ESCAPE);

        plan.addClickListener(event -> validateAndPlan());
        reset.addClickListener(event -> fireEvent(new ResetEvent(this, userPrompt)));

        binder.addStatusChangeListener(e -> plan.setEnabled(binder.isValid()));
        return new HorizontalLayout(plan, reset);
    }

    public void reset() {
        this.content.setValue(null);
    }

    public void setUserPrompt(UserPrompt userPrompt) {
        this.userPrompt = userPrompt;
        binder.readBean(userPrompt);
    }

    private void validateAndPlan() {
        try {
            binder.writeBean(userPrompt);
            fireEvent(new PlanEvent(this, userPrompt));
        } catch (ValidationException e) {
            e.printStackTrace();
        }
    }

    // Events
    public static abstract class CustomerFormEvent extends ComponentEvent<PromptForm> {
        private UserPrompt userPrompt;

        protected CustomerFormEvent(PromptForm source, UserPrompt userPrompt) {
            super(source, false);
            this.userPrompt = userPrompt;
        }

        public UserPrompt getUserPrompt() {
            return userPrompt;
        }
    }

    public static class PlanEvent extends CustomerFormEvent {
        PlanEvent(PromptForm source, UserPrompt userPrompt) {
            super(source, userPrompt);
        }
    }

    public static class ResetEvent extends CustomerFormEvent {
        ResetEvent(PromptForm source, UserPrompt userPrompt) {
            super(source, userPrompt);
        }
    }

    public <T extends ComponentEvent<?>> Registration addListener(Class<T> eventType,
                                                                  ComponentEventListener<T> listener) {
        return getEventBus().addListener(eventType, listener);
    }

}