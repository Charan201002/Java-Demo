import java.util.Scanner;
public class array3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the size of array: ");
        int size = sc.nextInt();
        String[] array = new String[size];
        System.out.println("Enter the names: ");
        for (int i = 0; i < array.length; i++) {
            array[i] = sc.next();
        }
        for (int i = 0; i < array.length; i++) {
            System.out.print(array[i]);
        }
    }
}
