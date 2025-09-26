package com.pluralsight;

public class Main {
    public static void main(String[] args) {
        Hello.sayHello();
        Hello.sayGoodbye();
        Hello.sayGoodMorning();

        Menu.displayMenu();
        Menu.displayMenu();

        String formatted = Format.formatName("Bob", "Smith");
        System.out.println(formatted);
    }
}
