class encap1{
   private String name="Amy";
    private int age = 23;
    public String getName(){
        return name;
    }
    public int getAge() {
        return age;
    }
}

public class Encap {
    static void main(String[] args) {
        encap1 obj = new encap1();
        System.out.println(obj.getName()+" "+obj.getAge());
    }
}
