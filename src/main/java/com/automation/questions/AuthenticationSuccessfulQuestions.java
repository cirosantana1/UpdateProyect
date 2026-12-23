package com.automation.questions;

import net.serenitybdd.screenplay.Question;
import static com.automation.userinterfaces.StorePage.LOGGED_IN_USERNAME;

public final class AuthenticationSuccessfulQuestions {
    private AuthenticationSuccessfulQuestions() {}
    public static Question<String> authenticationSuccessfulQuestions() {
        return ElementTextQuestions.elementTextQuestions(LOGGED_IN_USERNAME);
    }
}
