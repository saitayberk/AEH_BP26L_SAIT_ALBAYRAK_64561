public class Truck extends Vehicle {

    private double loadCapacity;

    public Truck(String registrationNumber,
                 String vinNumber,
                 String color,
                 double price,
                 double fuelConsumption,
                 double fuelLevel,
                 int mileage,
                 double loadCapacity) {

        super(registrationNumber, vinNumber, color, price,
                fuelConsumption, fuelLevel, mileage);

        this.loadCapacity = loadCapacity;
    }

    public double getLoadCapacity() {
        return loadCapacity;
    }
}