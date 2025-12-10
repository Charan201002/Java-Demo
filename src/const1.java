class A{
    A(){
    System.out.println("Hello");
    }
    A(int a){
        System.out.println(a);

    }
}

public class const1 {
    static void main(String[] args) {
        A obj = new A();
        A obj1 = new A(3);
    }
}
