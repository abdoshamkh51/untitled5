package task1;

import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);


        long a = sc.nextLong();
        char op = sc.next().charAt(0);
        long b = sc.nextLong();

        Calculater calc = new Calculater(a, op, b);
        System.out.println(calc.calculate());
    }
}