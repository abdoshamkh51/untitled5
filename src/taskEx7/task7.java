package taskEx7;

import java.util.Scanner;

public class task7 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int number = input.nextInt();

        try {

            String text = null;

            if (number == 0) {
                System.out.println(text.toUpperCase());
            } else {
                int result = 100 / number;
                System.out.println("Result = " + result);
            }

        } catch (NullPointerException e) {
            System.out.println("String is null.");

        } catch (ArithmeticException e) {
            System.out.println("Cannot divide by zero.");
        }


    }
}







