package com.automation.questions;

import net.serenitybdd.screenplay.Question;
import static com.automation.userinterfaces.StorePage.*;

public class HomePageQuestions {

    public static Question<String> homePageQuestions() {
        return ElementTextQuestions.elementTextQuestions(LBL_PRODUCT_STORE);
    }
}
