package org.example;

import net.datafaker.Faker;

public class Calculator {

    Faker faker = new Faker();

    public int multiply(){
        int x = faker.number().numberBetween(1,100);
        int y = faker.number().numberBetween(1,100);
        return x * y;
    }

    public int multiply(int count){
        int x = faker.number().numberBetween(1,100);
        int y = faker.number().numberBetween(1,100);
        int z = faker.number().numberBetween(1,100);
        return x * y * z;
    }
}
