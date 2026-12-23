package com.automation.models;

import java.time.Clock;
import java.time.YearMonth;
import java.util.Objects;
import java.util.Random;

/** Deterministic synthetic data; no third-party random generator required. */
public final class DataGenerator {
    private static final String[][] LOCATIONS = {
            {"Colombia", "Bogota"},
            {"Canada", "Toronto"},
            {"Venezuela", "Caracas"},
            {"Japon", "Tokyo"}
    };
    private DataGenerator() {}

    public static PurchaseData purchase(long seed, Clock clock) {
        Objects.requireNonNull(clock, "clock");
        Random random = new Random(seed);
        String[] location = LOCATIONS[random.nextInt(LOCATIONS.length)];
        YearMonth expires = YearMonth.now(clock).plusMonths(1 + random.nextInt(48));
        return new PurchaseData("QA Customer " + (100000 + random.nextInt(900000)),
                location[0], location[1], expires.getMonthValue(), expires.getYear());
    }
}
