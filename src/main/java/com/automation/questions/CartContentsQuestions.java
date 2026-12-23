package com.automation.questions;

import net.serenitybdd.screenplay.Question;
import static com.automation.userinterfaces.StorePage.PRODUCT_IN_CART;

public final class CartContentsQuestions {
    private CartContentsQuestions() {}
    public static Question<String> productNamed(String expectedProduct) {
        return ElementTextQuestions.elementTextQuestions(PRODUCT_IN_CART.of(expectedProduct));
    }
}
