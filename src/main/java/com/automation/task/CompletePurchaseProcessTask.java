package com.automation.task;

import com.automation.interactions.EnterSensitiveValue;
import com.automation.models.PurchaseData;
import com.automation.utils.TimeOuts;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;
import net.serenitybdd.screenplay.waits.WaitUntil;
import static com.automation.userinterfaces.StorePage.*;
import static net.serenitybdd.screenplay.Tasks.instrumented;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isClickable;

public class CompletePurchaseProcessTask implements Task {
    private final PurchaseData data;
    public CompletePurchaseProcessTask(PurchaseData data) { this.data = data; }
    @Override public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(Click.on(BTN_PLACE_ORDER),
                WaitUntil.the(TXT_NAME, isVisible()).forNoMoreThan(TimeOuts.element()).seconds(),
                Enter.theValue(data.getName()).into(TXT_NAME),
                Enter.theValue(data.getCountry()).into(TXT_COUNTRY),
                Enter.theValue(data.getCity()).into(TXT_CITY),
                EnterSensitiveValue.into(TXT_CREDIT_CARD, data.getCard()),
                Enter.theValue(data.getMonth()).into(TXT_MONTH),
                Enter.theValue(data.getYear()).into(TXT_YEAR),
                WaitUntil.the(BTN_PURCHASE, isClickable()).forNoMoreThan(TimeOuts.element()).seconds(),
                Click.on(BTN_PURCHASE));
    }
    public static CompletePurchaseProcessTask with(PurchaseData data) {
        return instrumented(CompletePurchaseProcessTask.class, data);
    }
}

