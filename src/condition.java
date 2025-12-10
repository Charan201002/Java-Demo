import java.util.Scanner;

public class condition {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the age: ");
        int age=sc.nextInt();
        if(age>=18){
            System.out.print("Eligible for License ");
        }else{
            System.out.print("Not Eligible for License ");
        }

    }
}
