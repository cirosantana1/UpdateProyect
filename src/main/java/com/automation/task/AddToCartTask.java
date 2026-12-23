package com.automation.task;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;

import static net.serenitybdd.screenplay.Tasks.instrumented;
import static com.automation.userinterfaces.StorePage.*;

public class AddToCartTask implements Task {

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(Click.on(BTN_ADD_TO_CART));
    }

    public static AddToCartTask addToCarTask(){
        return instrumented (AddToCartTask.class);
    }
}
