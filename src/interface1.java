interface aj{
    //void greet();
    int a=3;
    static int b=55;
    final int c = 67;
}
//class dem implements aj{
//    public void greet() {
//        System.out.println("Interface in java");
//    }
//}
public class interface1 {
    static void main(String[] args) {
//        dem obj =new dem();
//        obj.greet();
        System.out.println(aj.a);
        System.out.println(aj.b);
        System.out.println(aj.c);

    }
}
