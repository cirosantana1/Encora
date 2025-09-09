package org.example.utilities;
import com.github.javafaker.Faker;

public class DataGenerator {
    private static final Faker faker = new Faker();

    public static String getRandomFirstName() {
        return faker.name().firstName();
    }

    public static String getRandomLastName() {
        return faker.name().lastName();
    }

    public static String getRandomStreetAddress() {
        return faker.address().streetAddress();
    }

    public static String getRandomCity() {
        return faker.address().city();
    }

    public static String getRandomState() {
        return faker.address().state();
    }

    public static String getRandomZipCode() {
        return faker.address().zipCode();
    }

    public static String getRandomPhoneNumber() {
        return faker.phoneNumber().cellPhone();
    }

    public static String getRandomSSN() {
        return faker.idNumber().ssnValid();
    }

    public static String generatePassword() {
        int number = (int)(Math.random() * 90000) + 10000;
        return String.valueOf(number);
    }

}
