package vehicles;

public class Bike extends Vehicle {

    private boolean hasGear;

    public Bike(String vehicleNumber, String brand, double price, boolean hasGear) {
        super(vehicleNumber, brand, price);
        this.hasGear = hasGear;
    }

    @Override
    public void displayDetails() {
        System.out.println("----- Bike Details -----");
        System.out.println("Vehicle Number : " + vehicleNumber);
        System.out.println("Brand          : " + brand);
        System.out.println("Price          : ₹" + price);
        System.out.println("Has Gear       : " + (hasGear ? "Yes" : "No"));
    }
}