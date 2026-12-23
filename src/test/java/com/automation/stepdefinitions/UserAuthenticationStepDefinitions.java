package com.automation.stepdefinitions;

import com.automation.models.UserData;
import com.automation.interactions.AlertInteraction;
import com.automation.questions.AuthenticationSuccessfulQuestions;
import com.automation.questions.HomePageQuestions;
import com.automation.questions.RegistrationAlertTextQuestion;
import com.automation.task.LogInTask;
import com.automation.task.OpenTheApplicationTask;
import com.automation.task.SignUpTask;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.serenitybdd.screenplay.Actor;
import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;
import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;
import static org.hamcrest.Matchers.is;

public class UserAuthenticationStepDefinitions {
    private UserData account;

    @Given("the customer is on the product store page")
    public void openStore() {
        theActorInTheSpotlight().attemptsTo(OpenTheApplicationTask.called());
    }

    @Then("the page should be displayed")
    public void verifyStore() {
        theActorInTheSpotlight().should(seeThat(HomePageQuestions.homePageQuestions(), is("PRODUCT STORE")));
    }

    @When("the customer registers a new unique account")
    public void registerNewAccount() {
        account = UserData.unique();
        theActorInTheSpotlight().attemptsTo(SignUpTask.with(account));
    }

    @Given("the customer has a newly registered account")
    public void provisionAccount() {
        registerNewAccount();
        verifyAlert("Sign up successful.");
        // Reload to ensure that the sign-up modal has closed.
        theActorInTheSpotlight().attemptsTo(OpenTheApplicationTask.called());
    }

    @When("the customer logs in using the registered account")
    public void login() {
        theActorInTheSpotlight().attemptsTo(LogInTask.with(requireAccount()));
    }

    @When("the customer logs in with an incorrect password")
    public void incorrectPassword() {
        theActorInTheSpotlight().attemptsTo(LogInTask.with(requireAccount().withIncorrectPassword()));
    }

    @When("the customer logs in using a unique unregistered account")
    public void unknownAccount() {
        theActorInTheSpotlight().attemptsTo(LogInTask.with(UserData.unique()));
    }

    @Then("the system displays the alert {string}")
    public void verifyAlert(String expected) {
        Actor actor = theActorInTheSpotlight();
        actor.attemptsTo(AlertInteraction.captureAndAccept());
        actor.should(seeThat("alert message",
                RegistrationAlertTextQuestion.registrationAlertTextQuestion(), is(expected)));
    }

    @Then("the username is displayed in the authenticated header")
    public void verifyAuthenticated() {
        theActorInTheSpotlight().should(seeThat("authenticated username",
                AuthenticationSuccessfulQuestions.authenticationSuccessfulQuestions(),
                is("Welcome " + requireAccount().getUsername())));
    }

    private UserData requireAccount() {
        if (account == null) throw new IllegalStateException("Register an account before using it");
        return account;
    }
}
