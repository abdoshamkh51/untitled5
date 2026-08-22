package taskEx6;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;
public class task6 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        try {
            File file = new File("data.txt");
            Scanner scanner = new Scanner(file);

            while (scanner.hasNextLine()) {
                System.out.println(scanner.nextLine());
            }



        } catch (FileNotFoundException e) {
            System.out.println("File not found.");
        }
    }
}







