import java.util.Scanner;

class person1{
    public void details(String name, int age){
        System.out.println(name +" "+ age);
    }
}

public class Methods2 {
    static void main(String[] args) {
        person1 obj=new person1();
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the person details");
       String name=sc.nextLine();
       int age = sc.nextInt();
       obj.details(name,age);
       obj.details("Kajal",23);
    }
}
