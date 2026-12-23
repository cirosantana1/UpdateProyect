package com.automation.questions;

import net.serenitybdd.screenplay.Question;
import static com.automation.userinterfaces.StorePage.LBL_PRODUCT_NAME;
import static com.automation.userinterfaces.StorePage.PRODUCT_DESCRIPTION;

public final class ProductDetailsQuestions {
    private ProductDetailsQuestions() {}
    public static Question<String> name() {
        return ElementTextQuestions.elementTextQuestions(LBL_PRODUCT_NAME);
    }
    public static Question<String> description() {
        return ElementTextQuestions.elementTextQuestions(PRODUCT_DESCRIPTION);
    }
}
