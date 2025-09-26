package com.pluralsight;

import java.sql.SQLOutput;

public class Main {
    public static void main(String[] args) {
        Hello.sayHello();
        Hello.sayGoodbye();
        Hello.sayGoodMorning();

        Menu.displayMenu();
        Menu.displayMenu();

        String formatted = Format.formatName("Bob", "Smith");
        System.out.println(formatted);

        boolean even = CompareNumbers.isEven(10);
        System.out.println(even);

        boolean positive = CompareNumbers.isPositive(-1.9999);
        System.out.println(positive);
    }
}
