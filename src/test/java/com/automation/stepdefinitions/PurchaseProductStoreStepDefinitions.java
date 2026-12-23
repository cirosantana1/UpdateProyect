package com.automation.stepdefinitions;

import com.automation.interactions.AlertInteraction;
import com.automation.models.DataGenerator;
import com.automation.questions.CartContentsQuestions;
import com.automation.questions.ProductDetailsQuestions;
import com.automation.questions.RegistrationAlertTextQuestion;
import com.automation.questions.ThanksPurchaseQuestions;
import com.automation.task.AccessCartTask;
import com.automation.task.AddToCartTask;
import com.automation.task.ChooseCategoryTask;
import com.automation.task.ChooseProductTask;
import com.automation.task.CompletePurchaseProcessTask;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import java.time.Clock;
import java.time.Instant;
import java.time.ZoneOffset;
import java.util.concurrent.ThreadLocalRandom;
import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;
import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;
import static org.hamcrest.Matchers.*;

public class PurchaseProductStoreStepDefinitions {
    private String selectedProduct;

    @When("the user chooses the category {string}")
    public void chooseCategory(String category) {
        theActorInTheSpotlight().attemptsTo(ChooseCategoryTask.chooseCategoryTask(category));
    }

    @And("selects the product {string}")
    public void selectProduct(String product) {
        selectedProduct = product;
        theActorInTheSpotlight().attemptsTo(ChooseProductTask.chooseProductTask(product));
    }

    @Then("the selected product is displayed along with its description")
    public void verifyProductDetails() {
        theActorInTheSpotlight().should(
                seeThat("selected product name", ProductDetailsQuestions.name(), is(requireProduct())),
                seeThat("non-empty product description", ProductDetailsQuestions.description(),
                        allOf(notNullValue(), not(isEmptyString()))));
    }

    @When("the user adds the product to the cart")
    public void addToCart() {
        theActorInTheSpotlight().attemptsTo(AddToCartTask.addToCarTask());
    }

    @Then("the system confirms that the product has been successfully added")
    public void verifyAdded() {
        theActorInTheSpotlight().attemptsTo(AlertInteraction.captureAndAccept());
        theActorInTheSpotlight().should(seeThat("add-to-cart confirmation",
                RegistrationAlertTextQuestion.registrationAlertTextQuestion(), is("Product added")));
    }

    @When("the user accesses the cart")
    public void openCart() {
        theActorInTheSpotlight().attemptsTo(AccessCartTask.accessCarTask());
    }

    @Then("the previously added product is displayed")
    public void verifyCart() {
        String product = requireProduct();
        theActorInTheSpotlight().should(seeThat("product in cart",
                CartContentsQuestions.productNamed(product), is(product)));
    }

    @When("the user completes the purchase process")
    public void completePurchase() {
        long seed = Long.getLong("qa.seed", ThreadLocalRandom.current().nextLong());
        Instant instant = Instant.parse(System.getProperty("qa.instant", Instant.now().toString()));
        System.out.printf("Purchase reproduction: qa.seed=%d qa.instant=%s%n", seed, instant);
        theActorInTheSpotlight().attemptsTo(CompletePurchaseProcessTask.with(
                DataGenerator.purchase(seed, Clock.fixed(instant, ZoneOffset.UTC))));
    }

    @Then("the system displays the thanks message for your purchase")
    public void verifyPurchase() {
        theActorInTheSpotlight().should(seeThat("purchase confirmation",
                ThanksPurchaseQuestions.confirmation(), is("Thank you for your purchase!")));
    }

    private String requireProduct() {
        if (selectedProduct == null) throw new IllegalStateException("Select a product before validating it");
        return selectedProduct;
    }
}
