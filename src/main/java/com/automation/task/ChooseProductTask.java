package com.automation.task;

import com.automation.utils.TimeOuts;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Scroll;
import net.serenitybdd.screenplay.waits.WaitUntil;

import static com.automation.userinterfaces.StorePage.PRODUCT;
import static net.serenitybdd.screenplay.Tasks.instrumented;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isClickable;

public class ChooseProductTask implements Task {
    private final String product;

    public ChooseProductTask(String product) {
        this.product = product;
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(WaitUntil.the(PRODUCT.of(product), isClickable()).forNoMoreThan(TimeOuts.element()).seconds(),
                Scroll.to(PRODUCT.of(product)), Click.on(PRODUCT.of(product)));
    }

    public static ChooseProductTask chooseProductTask(String product) {
        return instrumented(ChooseProductTask.class, product);
    }
}
