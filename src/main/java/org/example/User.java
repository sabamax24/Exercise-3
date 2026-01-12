package org.example;

import net.datafaker.Faker;

public class User {

    String name;
    String email;
    Address address;

    public User(String name){
        Faker faker = new Faker();
        this.name = faker.name().fullName();
        this.address = new Address();
    }

    public User(String name, String email){
        Faker faker = new Faker();
        this.name = faker.name().fullName();
        this.email = faker.internet().emailAddress();
        this.address = new Address();

    }
}
