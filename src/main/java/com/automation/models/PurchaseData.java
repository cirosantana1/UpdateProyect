package com.automation.models;

public final class PurchaseData {
    private final String name;
    private final String country;
    private final String city;
    private final int month;
    private final int year;

    public PurchaseData(String name, String country, String city, int month, int year) {
        this.name = name;
        this.country = country;
        this.city = city;
        this.month = month;
        this.year = year;
    }

    public String getName() {
        return name;
    }

    public String getCountry() {
        return country;
    }

    public String getCity() {
        return city;
    }

    public String getCard() {
        return "4111111111111111";
    } // public synthetic test number; never a real card.

    public String getMonth() {
        return Integer.toString(month);
    }

    public String getYear() {
        return Integer.toString(year);
    }

    @Override
    public String toString() {
        return "Synthetic purchase data";
    }
}
