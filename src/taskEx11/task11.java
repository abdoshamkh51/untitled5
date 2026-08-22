package taskEx11;

import java.util.Scanner;

public class task11 {
    public static void main(String[] args) {


        try {
            int result = 20 / 0;
            System.out.println(result);

        } catch (ArithmeticException e) {
            System.out.println("Cannot divide by zero.");

        } finally {
            System.out.println("Finally block always executes.");
        }
    }
}







