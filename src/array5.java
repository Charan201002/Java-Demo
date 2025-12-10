/*public class array5 {
    static void main(String[] args) {
        int array[][]={
                {2,3,4},{4,5,6},{9,0,3}
        };
        for (int i=0;i<3;i++){
            for(int j=0;j<3;j++){
                System.out.print(array[i][j]);
            }
            System.out.println();
        }
    }
}
*/

//by user input matrix array

import java.util.Scanner;

public class array5
{
    public static void main(String[] args)
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter numbers of rows and column");
        int r=sc.nextInt();
        int c=sc.nextInt();
        int [][] array=new int[r][c];
        System.out.println("enter the array elements");
        for(int i=0;i<3;i++)
        {
            for(int j=0;j<3;j++)
            {
                array[i][j]=sc.nextInt();
            } System.out.println();

        }
        for(int i=0;i<3;i++)
        {
            for(int j=0;j<3;j++)
            {
                System.out.print(array[i][j]);
            }
            System.out.println();
        }

    }
}