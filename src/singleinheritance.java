interface Animal {
    void eat();
}
class Dogg implements Animal {
    public void eat() {
        System.out.println("Dog is eating.");
    }

    public void bark() {
        System.out.println("Dog is barking.");
    }
}

public class singleinheritance {
    public static void main(String[] args) {
        Dogg d = new Dogg();
        d.eat();
        d.bark();
    }
}
