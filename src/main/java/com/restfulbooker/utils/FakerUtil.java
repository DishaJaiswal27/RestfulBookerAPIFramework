package com.restfulbooker.utils;

import net.datafaker.Faker;

public final class FakerUtil {

    private static final Faker faker = new Faker();

    private FakerUtil() {

    }

    public static String getFirstName() {
        return faker.name().firstName();
    }

    public static String getLastName() {
        return faker.name().lastName();
    }

    public static int getPrice() {
        return faker.number().numberBetween(100, 1000);
    }

    public static String getAdditionalNeeds() {
        return faker.food().dish();
    }

}