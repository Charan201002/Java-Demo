class Person {
    String name;
    int age;
    String address;

    void display() {
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Address: " + address);
    }
}

public class MainPerson {
    public static void main(String[] args) {
        Person p = new Person();
        p.name = "Ram";
        p.age = 25;
        p.address = "Bangalore";
        p.display();
    }
}
