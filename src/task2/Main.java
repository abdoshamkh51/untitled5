package task2;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        double x = sc.nextDouble();
        double p = sc.nextDouble();

        TShirt shirt = new TShirt(x, p);

        System.out.printf("%.2f\n", shirt.getOriginalPrice());

    }
}
