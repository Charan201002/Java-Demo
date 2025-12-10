class java{
    public void greet(){
        System.out.println("Hello Charan");
    }
    public int add(int a,int b){
        return a+b;
    }
    public int sub(int a,int b){
        return a-b;
    }
    public int ui(int a,int b){
        return a*b;
    }
}

public class MethodObject {
    static void main(String[] args) {
        java obj = new java();
        obj.greet();
        int r= obj.add(7,3);
        int re= obj.sub(10,3);
        int s= obj.ui(5,5);
        System.out.println("Add is: "+r);
        System.out.println("Sub is: "+re);
        System.out.println("Mul is: "+s);

    }
}
