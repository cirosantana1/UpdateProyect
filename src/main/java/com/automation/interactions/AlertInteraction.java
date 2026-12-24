package com.automation.interactions;

import com.automation.utils.TimeOuts;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Interaction;
import net.serenitybdd.screenplay.abilities.BrowseTheWeb;
import org.openqa.selenium.Alert;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class AlertInteraction implements Interaction {
    public static final String ALERT_TEXT = "lastAlertText";

    @Override
    public <T extends Actor> void performAs(T actor) {
        Alert alert = new WebDriverWait(BrowseTheWeb.as(actor).getDriver(), Duration.ofSeconds(TimeOuts.alert()))
                .until(ExpectedConditions.alertIsPresent());
        actor.remember(ALERT_TEXT, alert.getText());
        alert.accept();
    }

    public static AlertInteraction captureAndAccept() {
        return new AlertInteraction();
    }
}
