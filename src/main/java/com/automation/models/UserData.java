package com.automation.models;

import java.util.Objects;
import java.util.UUID;

/**
 * Synthetic, scenario-scoped credentials. Never use real account credentials.
 */
public final class UserData {
    private final String username;
    private final String password;

    private UserData(String username, String password) {
        this.username = Objects.requireNonNull(username);
        this.password = Objects.requireNonNull(password);
    }

    public static UserData unique() {
        String id = UUID.randomUUID().toString().substring(0,12);
        return new UserData("qa_" + id + "@outlook.com",
                "Qa!" + UUID.randomUUID().toString().substring(0,12));
    }

    public UserData withIncorrectPassword() {
        return new UserData(username, "Wrong!" + UUID.randomUUID().toString().substring(0,12));
    }

    public String getUsername() {
        return username;
    }

    public String getPassword() {
        return password;
    }

    @Override
    public String toString() {
        return "Synthetic account (credentials redacted)";
    }
}
