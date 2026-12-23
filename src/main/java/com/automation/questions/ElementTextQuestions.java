package com.automation.questions;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.targets.Target;

public class ElementTextQuestions implements Question<String> {
    private final Target element;

    public ElementTextQuestions(Target element) {
        this.element = element;
    }

    @Override
    public String answeredBy(Actor actor) {
        return element.resolveFor(actor).waitUntilVisible().getText().strip();
    }

    public static ElementTextQuestions elementTextQuestions(Target element) {
        return new ElementTextQuestions(element);
    }
}
