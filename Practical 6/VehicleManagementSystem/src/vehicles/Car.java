package vehicles;

public class Car extends Vehicle {

    private int numberOfDoors;

    public Car(String vehicleNumber, String brand, double price, int numberOfDoors) {
        super(vehicleNumber, brand, price);
        this.numberOfDoors = numberOfDoors;
    }

    @Override
    public void displayDetails() {
        System.out.println("----- Car Details -----");
        System.out.println("Vehicle Number : " + vehicleNumber);
        System.out.println("Brand          : " + brand);
        System.out.println("Price          : ₹" + price);
        System.out.println("Number of Doors: " + numberOfDoors);
    }
}