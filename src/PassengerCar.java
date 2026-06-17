public class PassengerCar extends Vehicle {

    private int numberOfDoors;

    public PassengerCar(String registrationNumber,
                        String vinNumber,
                        String color,
                        double price,
                        double fuelConsumption,
                        double fuelLevel,
                        int mileage,
                        int numberOfDoors) {

        super(registrationNumber, vinNumber, color, price,
                fuelConsumption, fuelLevel, mileage);

        this.numberOfDoors = numberOfDoors;
    }

    public int getNumberOfDoors() {
        return numberOfDoors;
    }
}