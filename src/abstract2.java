abstract class demo1{
    abstract  void display();
    abstract  void show();
    void java(){
        System.out.println("normal methods");
    }
}
class abc extends demo1{
    void display(){
        System.out.println("abstract classes and methods");
    }
    void show() {
        System.out.println("Welcome developer charan");
    }
}
public class abstract2 {
    static void main(String[] args) {
        abc obj=new abc();
        obj.display();
        obj.show();
        obj.java();
    }
}
