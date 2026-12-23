package com.automation.questions;

import net.serenitybdd.screenplay.Question;
import static com.automation.userinterfaces.StorePage.LBL_THANKYOU_PURCHASE;

public final class ThanksPurchaseQuestions {
    private ThanksPurchaseQuestions() {}
    public static Question<String> confirmation() {
        return ElementTextQuestions.elementTextQuestions(LBL_THANKYOU_PURCHASE);
    }
}
