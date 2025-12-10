public class Variable {
    int b=10; //instance variable
    static int c= 10; // static variable
    public static void main(String[] args){
        int a=10; //local variable
        System.out.println(a);
        System.out.println(c);

        // Create an object to access instance variable b
        Variable osbj = new Variable();
        System.out.println(osbj.b);
    }
}
