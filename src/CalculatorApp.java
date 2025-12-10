import java.util.Scanner;

class Calculator {
    double add(double a, double b)
    {
        return a + b;
    }
    double sub(double a, double b) { return a - b; }
    double mul(double a, double b) { return a * b; }
    double div(double a, double b) { return a / b; }
}

public class CalculatorApp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Calculator c = new Calculator();
        System.out.println("Enter Num 1: ");
        double x = sc.nextDouble();
        System.out.println("Enter Num 2: ");

        double y = sc.nextDouble();

        System.out.println("Add: " + c.add(x, y));
        System.out.println("Sub: " + c.sub(x, y));
        System.out.println("Mul: " + c.mul(x, y));
        System.out.println("Div: " + c.div(x, y));
    }
}
