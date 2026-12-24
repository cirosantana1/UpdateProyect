package com.automation.questions;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;
import static com.automation.interactions.AlertInteraction.ALERT_TEXT;

public class AlertTextQuestion implements Question<String> {
    @Override public String answeredBy(Actor actor) {
        String message = actor.recall(ALERT_TEXT);
        if (message == null) throw new IllegalStateException("No alert captured for this actor");
        return message;
    }

    public static AlertTextQuestion alertTextQuestion() {
        return new AlertTextQuestion();
    }
}
