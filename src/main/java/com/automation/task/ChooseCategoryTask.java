package com.automation.task;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;

import static net.serenitybdd.screenplay.Tasks.instrumented;
import static com.automation.userinterfaces.StorePage.*;

public class ChooseCategoryTask implements Task {

    private final String category;

    public ChooseCategoryTask(String category) {
        this.category = category;
    }


    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                Click.on(CATEGORY.of(category)));
    }


    public static ChooseCategoryTask chooseCategoryTask(String category) {
        return instrumented(ChooseCategoryTask.class, category);
    }
}
