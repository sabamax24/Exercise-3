package org.example;

import net.datafaker.Faker;

public class Product {
    int price;
    int discount;

    void initProduct(){
        Faker faker = new Faker();
        price = faker.number().numberBetween(1,500);
        discount = faker.number().numberBetween(1,100);
    }

    public double calculatePriceAfterDiscount(){
        double doublePrice = price;
        double doubleDiscount = discount;
        return doublePrice - doublePrice * (doubleDiscount/100);
    }
}
