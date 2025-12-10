public class StarProblem {
    public static void main(String[] args) {
        int n = 1;
        for (int i = 1; i <= 6; i++) {
            for (int j = 1; j <= i; j++)
            {
//               System.out.print(" * ");
//                System.out.print(i);
//                System.out.print(j);
                System.out.print(n+" ");
                n++;
            }
            System.out.println(); //next line after printing the pattern
        }
    }
}
