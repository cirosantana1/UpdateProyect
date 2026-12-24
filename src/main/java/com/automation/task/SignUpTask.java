package com.automation.task;

import com.automation.models.UserData;
import com.automation.interactions.EnterSensitiveValue;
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

public class SignUpTask implements Task {
    private final UserData user;

    public SignUpTask(UserData user) {
        this.user = user;
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(Click.on(BTN_SIGNUP),
                WaitUntil.the(USER_NAME_SIGN, isVisible()).forNoMoreThan(TimeOuts.element()).seconds(),
                Enter.theValue(user.getUsername()).into(USER_NAME_SIGN),
                EnterSensitiveValue.into(PASSWORD_SIGN, user.getPassword()),
                WaitUntil.the(BTN_CONFIRM_SIGNUP, isClickable()).forNoMoreThan(TimeOuts.element()).seconds(),
                Click.on(BTN_CONFIRM_SIGNUP));
    }

    public static SignUpTask with(UserData user) {
        return instrumented(SignUpTask.class, user);
    }
}

