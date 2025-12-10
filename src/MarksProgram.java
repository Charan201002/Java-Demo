import java.util.Scanner;

public class MarksProgram {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Marks : ");
        int m = sc.nextInt();

        if (m>90) {
            System.out.println(" Grade is A");
        } else if (m>80) {
            System.out.println(" Grade is B");
        }else if (m>70) {
            System.out.println(" Grade is C");
        }else if (m>60) {
            System.out.println(" Grade is D");
        }
        else {
            System.out.println("Grade is F");
        }

        sc.close();
    }
}

