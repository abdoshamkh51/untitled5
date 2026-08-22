package taskEx2;

import java.util.Scanner;

public class task {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);




                System.out.print("Enter a number: ");
                String number = input.nextLine();

                try {
                    int value = Integer.parseInt(number);
                    System.out.println("Number = " + value);
                } catch (NumberFormatException e) {
                    System.out.println("Invalid number format.");
                }




    }
}







