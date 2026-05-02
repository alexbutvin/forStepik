package org.example.lecture1;

public class variables {

    byte b = 10;
    short sh = 11;
    int i = 111;
    long l = 12345678;
    long l2 = 12_345_678;
    double d = 1.2;
    float f = 1.2f;
    char c = 'a';
    boolean flag = true;

    public static void main(String[] args) {
        User user = new User();
        user.name = "John";
        user.age = 10;
        user.sayHi();

        String string = "Строка";
    }

}

class User {

    String name;
    int age;

    public void sayHi() {
        System.out.println("Hi");
    }

}