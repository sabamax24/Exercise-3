package org.example;

public class Main {

    public static void main(String[] args) {

        System.out.println("Exe-1");

        Car car = new Car();
        car.generateCarInfo();
        car.printInfo();

        System.out.println("Exe-2");

        User user1 = new User("");
        System.out.println(user1.name);

        User user2 = new User("", "");
        System.out.println(user1.name + ", " + user2.email); // იგივე სახელით
        System.out.println(user2.name + ", " + user2.email); // სხვა სახელით

        System.out.println("Exe-3");

        Student student = new Student();
        /*
        student.setName("Saba");
        student.setAge(28);
        student.setGrade('A');
        System.out.println(student.getName());
        System.out.println(student.getAge());
        System.out.println(student.getGrade());
         */

        System.out.println(student.getName());
        System.out.println(student.getAge());
        System.out.println(student.getGrade());

        System.out.println("Exe-4");

        Calculator calculator = new Calculator();
        System.out.println(calculator.multiply());
        System.out.println(calculator.multiply(3)); // სამი უბრალოდ რომ სამი რიცხვი გვინდა დააგენერიროს ფეიკერმა, 3 იქნება თუ 99 აზრი არ აქვს

        System.out.println("Exe-5");

        Book book = new Book();
        book.generateBookData();
        String bookDescription = book.toString();
        System.out.println(bookDescription);

        System.out.println("Exe-6");

        BankAccount bankAccount = new BankAccount();
        bankAccount.initialBalance();
        bankAccount.checkLimit();

        System.out.println("Exe-7");

        Product product = new Product();
        product.initProduct();
        System.out.println(product.calculatePriceAfterDiscount());

        System.out.println("Exe-8");

        System.out.println("User1 Info");
        System.out.println();

        // იუზერ კლასის name/email ლაინებს აღარ ჩამოვწერ და მარტო ადრესისას დავამატებ

        System.out.println(user1.address.country);
        System.out.println(user1.address.city);
        System.out.println(user1.address.street);
        System.out.println();

        System.out.println("User2 Info");
        System.out.println();

        System.out.println(user2.address.country);
        System.out.println(user2.address.city);
        System.out.println(user2.address.street);

        System.out.println("Exe-9"); // By the helping hand of Google/ChatGPT *იმედია ეს არის ის ზედმეტი/ბონუსი ამოცანა*

        Studenttt s1 = new Studenttt();
        Studenttt s2 = new Studenttt();

        System.out.println(s1.equals(s2));

    }

}
