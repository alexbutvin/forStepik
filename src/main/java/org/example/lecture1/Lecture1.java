package org.example.lecture1;

public class Lecture1 {

    public static String classMessage = "Print:";

    public static void main(String[] args) {
        printMessage(classMessage);
        //printMessage(String.valueOf(calculateSqrt(5)));
        for (int i = 0; i < 10; i++) {  //fori
            printMessage(String.valueOf(calculateSqrt(i)));
        }
    }

    public static int calculateSqrt(int x) {
        return x * x;
    }

    public static void printMessage(String string) {
        System.out.println(string); //sout
    }
}



