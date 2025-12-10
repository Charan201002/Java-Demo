import java.util.Scanner;

public class User {
    static void main() {
        Scanner sc= new Scanner(System.in);
        System.out.println("Enter the name:");
        String name=sc.nextLine();
        System.out.println("Enter age:");
        int age=sc.nextInt();
        System.out.println("Student name is: "+name+" and age is: "+age );
    }
}
