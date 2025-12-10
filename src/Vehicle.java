class VehicleDetails {
    String vehicleName;
    String regNo;
    double price;
    String color;

    VehicleDetails(String vName, String rNo, double p, String c) {
        vehicleName = vName;
        regNo = rNo;
        price = p;
        color = c;
    }

    public void showDetails() {
        System.out.println("Vehicle Name: " + vehicleName);
        System.out.println("Registration No: " + regNo);
        System.out.println("Price: " + price);
        System.out.println("Color: " + color);
    }
}

public class Vehicle {
    public static void main(String[] args) {
        VehicleDetails v1 = new VehicleDetails("Honda City", "KA01AB0000", 1200000, "White");
        v1.showDetails();
    }
}
