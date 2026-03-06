package com.demoqa.utils;

import com.github.javafaker.Faker;

public class FakerUtils {

    private static final Faker faker = new Faker();

    private FakerUtils() {}

    public static String getFirstName()   { return faker.name().firstName(); }
    public static String getLastName()    { return faker.name().lastName(); }
    public static String getFullName()    { return faker.name().fullName(); }
    public static String getEmail()       { return faker.internet().emailAddress(); }
    public static String getPhone()       { return faker.numerify("##########"); }
    public static String getAddress()     { return faker.address().streetAddress(); }
    public static String getCity()        { return faker.address().city(); }
    public static String getState()       { return faker.address().state(); }
    public static String getZipCode()     { return faker.address().zipCode(); }
    public static String getPassword()    { return faker.internet().password(8, 16, true, true); }
    public static String getUsername()    { return faker.name().username(); }
    public static int    getAge()         { return faker.number().numberBetween(18, 80); }
    public static String getSubject()     { return faker.educator().course(); }
}
