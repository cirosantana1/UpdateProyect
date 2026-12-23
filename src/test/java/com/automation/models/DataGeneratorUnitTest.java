package com.automation.models;

import org.junit.Test;
import java.time.Clock;
import java.time.Instant;
import java.time.YearMonth;
import java.time.ZoneOffset;
import static org.junit.Assert.*;

public class DataGeneratorUnitTest {
    private static final Clock CLOCK = Clock.fixed(Instant.parse("2026-12-21T00:00:00Z"), ZoneOffset.UTC);

    @Test public void equalSeedAndClockReproduceData() {
        PurchaseData a = DataGenerator.purchase(74L, CLOCK);
        PurchaseData b = DataGenerator.purchase(74L, CLOCK);
        assertEquals(a.getName(), b.getName());
        assertEquals(a.getCountry(), b.getCountry());
        assertEquals(a.getCity(), b.getCity());
        assertEquals(a.getMonth(), b.getMonth());
        assertEquals(a.getYear(), b.getYear());
    }

    @Test public void generatedExpirationIsAlwaysFuture() {
        for (long seed = 0; seed < 100; seed++) {
            PurchaseData data = DataGenerator.purchase(seed, CLOCK);
            YearMonth expiry = YearMonth.of(Integer.parseInt(data.getYear()), Integer.parseInt(data.getMonth()));
            assertTrue(expiry.isAfter(YearMonth.now(CLOCK)));
            assertNotNull(data.getName());
            assertFalse(data.getName().isEmpty());
        }
    }

    @Test public void generatedAccountsAreDistinctAndWrongPasswordPreservesUser() {
        UserData first = UserData.unique();
        UserData second = UserData.unique();
        assertNotEquals(first.getUsername(), second.getUsername());
        assertNotEquals(first.getPassword(), first.withIncorrectPassword().getPassword());
        assertEquals(first.getUsername(), first.withIncorrectPassword().getUsername());
        assertFalse(first.toString().contains(first.getPassword()));
    }
}
