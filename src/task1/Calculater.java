package task1;
import java.util.Scanner;
public class Calculater {
    long A, B;
    char op;

    Calculater(long A, char op, long B) {
        this.A = A;
        this.op = op;
        this.B = B;
    }

    long calculate() {
        switch (op) {
            case '+':
                return A + B;
            case '-':
                return A - B;
            case '*':
                return A * B;
            case '/':
                return A / B;
            default:
                return 0;
        }
    }
}
