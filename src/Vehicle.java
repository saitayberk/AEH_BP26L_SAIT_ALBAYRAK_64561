public abstract class Vehicle {

    protected String registrationNumber;
    protected String vinNumber;
    protected String color;
    protected double price;
    protected double fuelConsumption;
    protected double fuelLevel;
    protected int mileage;

    public Vehicle(String registrationNumber,
                   String vinNumber,
                   String color,
                   double price,
                   double fuelConsumption,
                   double fuelLevel,
                   int mileage) {

        this.registrationNumber = registrationNumber;
        this.vinNumber = vinNumber;
        this.color = color;
        this.price = price;
        this.fuelConsumption = fuelConsumption;
        this.fuelLevel = fuelLevel;
        this.mileage = mileage;
    }

    public void drive() {
        System.out.println("Vehicle is driving.");
    }

    public void refuel() {
        fuelLevel = 100;
        System.out.println("Vehicle refueled.");
    }
}
