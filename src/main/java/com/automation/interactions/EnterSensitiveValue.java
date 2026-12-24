package com.automation.interactions;

import com.automation.utils.TimeOuts;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Interaction;
import net.serenitybdd.screenplay.targets.Target;
import net.serenitybdd.screenplay.waits.WaitUntil;

import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

/**
 * Avoid putting secret values in instrumented Enter step descriptions.
 */
public final class EnterSensitiveValue implements Interaction {
    private final Target target;
    private final String value;

    private EnterSensitiveValue(Target target, String value) {
        this.target = target;
        this.value = value;
    }

    public static EnterSensitiveValue into(Target target, String value) {
        return new EnterSensitiveValue(target, value);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(WaitUntil.the(target, isVisible()).forNoMoreThan(TimeOuts.element()).seconds());
        target.resolveFor(actor).clear();
        target.resolveFor(actor).sendKeys(value);
    }

    @Override
    public String toString() {
        return "Enter synthetic sensitive value (redacted)";
    }
}

