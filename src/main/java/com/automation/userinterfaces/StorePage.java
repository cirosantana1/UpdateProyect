package com.automation.userinterfaces;

import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public final class StorePage {
    private StorePage() {}
    public static final Target LBL_PRODUCT_STORE = Target.the("store title").located(By.id("nava"));
    public static final Target BTN_SIGNUP = Target.the("open registration").located(By.id("signin2"));
    public static final Target USER_NAME_SIGN = Target.the("registration username").located(By.id("sign-username"));
    public static final Target PASSWORD_SIGN = Target.the("registration password").located(By.id("sign-password"));
    public static final Target BTN_CONFIRM_SIGNUP = Target.the("submit registration")
            .locatedBy("//div[@id='signInModal']//button[normalize-space()='Sign up']");
    public static final Target BTN_LOGIN = Target.the("open login").located(By.id("login2"));
    public static final Target USER_NAME_LOGIN = Target.the("login username").located(By.id("loginusername"));
    public static final Target PASSWORD_LOGIN = Target.the("login password").located(By.id("loginpassword"));
    public static final Target BTN_LOGIN_LOGIN = Target.the("submit login")
            .locatedBy("//div[@id='logInModal']//button[normalize-space()='Log in']");
    public static final Target LOGGED_IN_USERNAME = Target.the("authenticated username").located(By.id("nameofuser"));
    public static final Target CATEGORY = Target.the("category {0}")
            .locatedBy("//a[@id='itemc' and normalize-space()='{0}']");
    public static final Target PRODUCT = Target.the("catalog product {0}")
            .locatedBy("//*[@id='tbodyid']//h4//a[normalize-space()='{0}']");
    public static final Target PRODUCT_DESCRIPTION = Target.the("product description content")
            .locatedBy("//*[@id='more-information']//p");
    public static final Target LBL_PRODUCT_NAME = Target.the("product name")
            .located(By.cssSelector("#tbodyid h2.name"));
    public static final Target BTN_ADD_TO_CART = Target.the("add selected product to cart")
            .locatedBy("//*[@id='tbodyid']//a[normalize-space()='Add to cart']");
    public static final Target BTN_CART = Target.the("open cart").located(By.id("cartur"));
    public static final Target BTN_PLACE_ORDER = Target.the("place order")
            .locatedBy("//button[normalize-space()='Place Order']");
    public static final Target PRODUCT_IN_CART = Target.the("cart row for {0}")
            .locatedBy("//*[@id='tbodyid']//tr/td[2][normalize-space()='{0}']");
    public static final Target TXT_NAME = Target.the("customer name").located(By.id("name"));
    public static final Target TXT_COUNTRY = Target.the("country").located(By.id("country"));
    public static final Target TXT_CITY = Target.the("city").located(By.id("city"));
    public static final Target TXT_CREDIT_CARD = Target.the("test card").located(By.id("card"));
    public static final Target TXT_MONTH = Target.the("month").located(By.id("month"));
    public static final Target TXT_YEAR = Target.the("year").located(By.id("year"));
    public static final Target BTN_PURCHASE = Target.the("submit purchase")
            .locatedBy("//div[@id='orderModal']//button[normalize-space()='Purchase']");
    public static final Target LBL_THANKYOU_PURCHASE = Target.the("purchase confirmation")
            .locatedBy("//div[contains(@class,'sweet-alert')]//h2[normalize-space()='Thank you for your purchase!']");
}
