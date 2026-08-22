package taskEx9;

import java.util.Scanner;

public class task9 {
    public static void firstMethod() {
        int result = 10 / 0;
        System.out.println(result);
    }

    public static void secondMethod() {
        firstMethod();
    }
    public static void main(String[] args) {

        try {
            secondMethod();
        } catch (ArithmeticException e) {
            System.out.println("Exception reached main method.");
        }

    }
}







