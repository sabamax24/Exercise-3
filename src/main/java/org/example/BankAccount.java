package org.example;

import net.datafaker.Faker;

public class BankAccount {
    int balance;

    void initialBalance(){
        Faker faker = new Faker();
        balance = faker.number().numberBetween(50,150);
    }

    void checkLimit(){
        if (balance < 100){
            System.out.println("ბალანსი დაბალია");
        } else {
            System.out.println("ბალანსი ვალიდურია");
        }
    }
}
