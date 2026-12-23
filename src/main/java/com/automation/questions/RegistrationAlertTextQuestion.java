package com.automation.questions;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;
import static com.automation.interactions.AlertInteraction.ALERT_TEXT;

public class RegistrationAlertTextQuestion implements Question<String> {
    @Override public String answeredBy(Actor actor) {
        String message = actor.recall(ALERT_TEXT);
        if (message == null) throw new IllegalStateException("No alert captured for this actor");
        return message;
    }

    public static RegistrationAlertTextQuestion registrationAlertTextQuestion() {
        return new RegistrationAlertTextQuestion();
    }
}
