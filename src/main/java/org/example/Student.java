package org.example;

import net.datafaker.Faker;

public class Student {

    private String name;
    private int age;
    private char grade;

    public String getName(){
        return name;
    }
    public void setName(String name){
        this.name = name;
    }

    public int getAge(){
        return age;
    }
    public void setAge(int age){
        if (age > 0){
            this.age = age;
        }
    }

    public char getGrade(){
        return grade;
    }
    public void setGrade(char grade){
        this.grade = grade;
    }

    public Student(){
        Faker faker = new Faker();
        name = faker.name().fullName();
        age = faker.number().numberBetween(20,30);
        grade = faker.options().option('A', 'B', 'C', 'D', 'E', 'F');
    }
}
