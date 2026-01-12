package org.example;

import net.datafaker.Faker;

public class Address {

    String country;
    String city;
    String street;

    public Address(){
        Faker faker = new Faker();
        country = faker.address().country();
        city = faker.address().cityName();
        street = faker.address().streetAddress();
    }
}
