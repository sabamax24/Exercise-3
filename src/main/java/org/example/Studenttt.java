package org.example;

import net.datafaker.Faker;

public class Studenttt {

    private String studentId;

    public Studenttt(){
        Faker faker = new Faker();
        this.studentId = faker.idNumber().valid();
    }

    @Override
    public boolean equals(Object o){
        if (this == o)
            return true;

        if (o == null || getClass() != o.getClass())
            return false;

        Studenttt studenttt = (Studenttt) o;
        return studentId.equals(studenttt.studentId);

    }

}
