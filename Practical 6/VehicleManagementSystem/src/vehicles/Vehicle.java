package vehicles;

public abstract class Vehicle {

    protected String vehicleNumber;
    protected String brand;
    protected double price;

    public Vehicle(String vehicleNumber, String brand, double price) {
        this.vehicleNumber = vehicleNumber;
        this.brand = brand;
        this.price = price;
    }

    public abstract void displayDetails();
}