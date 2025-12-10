abstract class demo{
    abstract  void display();
//    abstract  void show();
}
class ab extends demo{
    void display(){
        System.out.println("abstract methods");
    }
}
public class abstract1 {
    static void main(String[] args) {
        ab obj=new ab();
        obj.display();
    }
}
