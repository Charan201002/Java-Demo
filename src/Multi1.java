class Vehicle12 {
    String color;

    Vehicle12(String color) {
        this.color = color;
    }

    public void vdetails() {
        System.out.println("Color: " + color);
    }
}

class Car1 extends Vehicle12 {
    String regno;
    double price;

    Car1(String regno, double price, String color) {
        super(color);
        this.regno = regno;
        this.price = price;
    }

    public void cdetails() {
        System.out.println("Car Details: " + color + " " + regno + " " + price);
    }
}

class Bike1 extends Car1 {
    String name;

    Bike1(String name, String regno, double price, String color) {
        super(regno, price, color);
        this.name = name;
    }

    public void bdetails() {
        System.out.println("Bike: " + name + " " + color + " " + regno + " " + price);
    }
}

public class Multi1 {
    public static void main(String[] args) {
        Bike1 obj = new Bike1("YAMAHA", "KA34HJ9999", 787879, "Racing Blue");
        Car1 obj1=new Car1("KA34SS8888",989999,"White");
        obj.vdetails();
        obj1.cdetails();
        obj.bdetails();
    }
}
