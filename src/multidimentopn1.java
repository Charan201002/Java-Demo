import java.util.Scanner;

public class multidimentopn1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the rows and coloms :");
        int r = sc.nextInt();
        int c = sc.nextInt();
        System.out.println("enter the rows and coloms :");
        int r1 = sc.nextInt();
        int c2 = sc.nextInt();
        int[][] array = new int[r][c];
        int[][] array1 = new int[r1][c2];
        int[][] c1 = new int[r][c2];
        System.out.println("enter the elementes of 1 matrix :");
        for (int i = 0; i < r; i++) {
            for (int j = 0; j < c; j++) {
                array[i][j] = sc.nextInt();
            }
        }
        System.out.println("enter the element for 2 matrix :");
        for (int i = 0; i < r1; i++) {
            for (int j = 0; j < c2; j++) {
                array1[i][j] = sc.nextInt();
            }
        }
        System.out.println("enter the element for 2 matrix :");
        for (int i = 0; i < r; i++) {
            for (int j = 0; j < c2; j++) {
                c1[i][j] = array[i][j] + array1[i][j];
            }
        }
        for (int i = 0; i < r; i++) {
            for (int j = 0; j < c; j++) {
                System.out.print(c1[i][j] + " ");
            }
        }
        System.out.println( );
    }
}