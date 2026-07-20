package task1;
import java.util.Scanner;
public class Main {
    public static void main(String[] args) {




        Scanner sc = new Scanner(System.in);

        long A = sc.nextLong();
        char op = sc.next().charAt(0);
        long B = sc.nextLong();

        Calculater calc = new Calculater(A, op, B);
        System.out.println(calc.calculate());



    }
}