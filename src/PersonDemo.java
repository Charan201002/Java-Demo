class Person5 {
    String name;
    int age;

    Person5(String n, int a) {
        name = n;
        age = a;
    }

    void details() {
        System.out.println(name);
        System.out.println(age);
    }
}

public class PersonDemo {
    public static void main(String[] args) {
        Person5 p = new Person5("Charan", 20);
        p.details();
    }
}
