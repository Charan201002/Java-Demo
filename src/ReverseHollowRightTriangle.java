public class ReverseHollowRightTriangle {
    public static void main(String[] args) {
        int n = 5;
        for (int i = n; i >= 1; i--) {
            for (int j = 1; j <= i; j++)
                System.out.print((j == 1 || j == i || i == n) ? "*" : " ");
            System.out.println();
        }
    }
}
