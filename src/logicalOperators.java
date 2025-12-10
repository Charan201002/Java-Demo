import java.util.Scanner;

public class logicalOperators {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter first number: ");
        int a = sc.nextInt();
        System.out.print("Enter second number: ");
        int b = sc.nextInt();

        System.out.println("Logical AND: " + (a > 5 && b > 0));
        System.out.println("Logical OR: " + (a > 5 || b > 0));
        System.out.println("Logical NOT: " + !(a > 0));

        sc.close();
    }
}
