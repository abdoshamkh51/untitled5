package taskEx4;

import java.util.Scanner;

public class task5 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);


        int[] numbers = {10, 20, 30, 40, 50};

        System.out.print("Enter index: ");
        int index = input.nextInt();

        try {
            System.out.println("Value = " + numbers[index]);
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Invalid index.");
        }



    }
}







