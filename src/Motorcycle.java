public class Motorcycle extends Vehicle {

    private boolean hasSidecar;

    public Motorcycle(String registrationNumber,
                      String vinNumber,
                      String color,
                      double price,
                      double fuelConsumption,
                      double fuelLevel,
                      int mileage,
                      boolean hasSidecar) {

        super(registrationNumber, vinNumber, color, price,
                fuelConsumption, fuelLevel, mileage);

        this.hasSidecar = hasSidecar;
    }

    public boolean getHasSidecar() {
        return hasSidecar;
    }
}