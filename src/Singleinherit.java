class Parent{
    public void demo1(){
        System.out.println("Hello");
    }
}
class Child extends Parent{
    public void demo2(){
        System.out.println("Hello Child");

    }
}
public class Singleinherit {
    static void main(String[] args) {
        Child c =new Child();
        c.demo1();
        c.demo2();
    }
}
