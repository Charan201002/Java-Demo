class Car {
    String name= "Maruti Swift";
    double price=800000;
    String color="White";
    String model="VXI";
    String regNo="KA 05 AB 5137";

    void display() {
        System.out.println("Car Details:");
        System.out.println("Name: " + name);
        System.out.println("Price: " + price);
        System.out.println("Color: " + color);
        System.out.println("Model: " + model);
        System.out.println("Reg No: " + regNo);
        System.out.println();
    }
}

class Bike {
    String name="Hero Splendor";
    double price=75000;
    String color="Black";

    void display() {
        System.out.println("Bike Details:");
        System.out.println("Name: " + name);
        System.out.println("Price: " + price);
        System.out.println("Color: " + color);
        System.out.println();
    }
}

public class Oop3 {
    public static void main(String[] args) {

        Car c = new Car();
        Bike b = new Bike();
        c.display();
        b.display();
    }
}
