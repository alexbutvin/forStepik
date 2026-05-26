package org.example.lecture1;

public class Lecture1 {

    public static String classMessage = "Print:";

    public static void main(String[] args) {
        intro();
        printMessage(classMessage);
        //printMessage(String.valueOf(calculateSqrt(5)));
        for (int i = 0; i < 5; i++) {  //fori
            printMessage(String.valueOf(calculateSqrt(i)));
        }
        outro();
    }

    public static void intro() {
        System.out.println("Начало программы");
    }

    public static void outro() {
        System.out.println("Конец программы.");
    }

    public static int calculateSqrt(int x) {
        return x * x;
    }

    public static void printMessage(String string) {
        System.out.println(string); //sout
    }
}



