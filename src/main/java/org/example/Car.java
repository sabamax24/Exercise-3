package org.example;

import net.datafaker.Faker;

public class Car {

    String brand;
    String model;
    int year;

    public void generateCarInfo(){
        Faker faker = new Faker();
        brand = faker.brand().car();
        model = faker.vehicle().model();
        year = faker.number().numberBetween(2020,2025);
    }

    public void printInfo(){
        System.out.println("Car information: Brand - " + brand + ", Model - " + model + ", Year - " +year);
    }

}
