package vehicles;

public class Truck extends Vehicle {

    private double loadCapacity;

    public Truck(String vehicleNumber, String brand, double price, double loadCapacity) {
        super(vehicleNumber, brand, price);
        this.loadCapacity = loadCapacity;
    }

    @Override
    public void displayDetails() {
        System.out.println("----- Truck Details -----");
        System.out.println("Vehicle Number : " + vehicleNumber);
        System.out.println("Brand          : " + brand);
        System.out.println("Price          : ₹" + price);
        System.out.println("Load Capacity  : " + loadCapacity + " tons");
    }
}