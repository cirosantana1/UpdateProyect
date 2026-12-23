package com.automation.task;

import net.serenitybdd.model.environment.EnvironmentSpecificConfiguration;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Open;
import net.thucydides.model.environment.SystemEnvironmentVariables;
import net.thucydides.model.util.EnvironmentVariables;

import java.net.URI;

public class OpenTheApplicationTask {
    private OpenTheApplicationTask() {}
    private static final String BASE_URL_KEY = "app.base.url";

    public static Task called() {
        EnvironmentVariables env = SystemEnvironmentVariables.createEnvironmentVariables();
        String baseUrl = EnvironmentSpecificConfiguration.from(env)
                .getOptionalProperty(BASE_URL_KEY)
                .orElseThrow(() -> new IllegalStateException("Missing " + BASE_URL_KEY + " in serenity.conf"));

        URI uri = URI.create(baseUrl.strip());
        if (!"https".equalsIgnoreCase(uri.getScheme()) || uri.getHost() == null) {
            throw new IllegalArgumentException(BASE_URL_KEY + " must be an HTTPS URL");
        }
        return Task.where("{0} opens the application", Open.url(uri.toString()));
    }
}
