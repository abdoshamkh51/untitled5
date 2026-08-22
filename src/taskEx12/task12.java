package taskEx12;

import java.util.Scanner;

public class task12 {
    public static void main(String[] args) {

        try {

            System.out.println("Outer try started.");

            try {

                int result = 10 / 0;
                System.out.println(result);

            } catch (NullPointerException e) {

                System.out.println("Inner catch.");

            }

        } catch (ArithmeticException e) {

            System.out.println("Outer catch handled ArithmeticException.");
        }
    }
}







