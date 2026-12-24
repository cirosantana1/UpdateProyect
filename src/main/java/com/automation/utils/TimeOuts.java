package com.automation.utils;

import net.serenitybdd.model.environment.EnvironmentSpecificConfiguration;
import net.thucydides.model.environment.SystemEnvironmentVariables;

public final class TimeOuts {

    private TimeOuts() {
    }

    public static int element() {
        return read("qa.timeout.element.seconds");
    }

    public static int alert() {
        return read("qa.timeout.alert.seconds");
    }

    private static int read(String key) {
        String value = EnvironmentSpecificConfiguration
                .from(SystemEnvironmentVariables.createEnvironmentVariables())
                .getOptionalProperty(key)
                .orElseThrow(() -> new IllegalStateException("Falta la propiedad " + key));
        return Integer.parseInt(value.trim());
    }
}