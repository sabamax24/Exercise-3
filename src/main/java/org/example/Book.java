package org.example;

import net.datafaker.Faker;

public class Book {
    String title;
    String author;
    int pages;

    void generateBookData(){
        Faker faker = new Faker();
        title = faker.book().title();
        author = faker.book().author();
        pages = faker.number().numberBetween(300,500);
    }
    @Override
    public String toString(){
        return "Title is - " + title + "\nAuthor is - " + author + "\nPages are - " + pages;
    }

}
