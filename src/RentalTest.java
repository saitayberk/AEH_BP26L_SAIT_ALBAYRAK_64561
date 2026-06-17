public class RentalTest {

    public static void main(String[] args) {

        PassengerCar car = new PassengerCar(
                "CAR001",
                "VIN111",
                "Red",
                25000,
                6.5,
                50,
                10000,
                4);

        Truck truck = new Truck(
                "TRK001",
                "VIN222",
                "Blue",
                50000,
                12.0,
                80,
                50000,
                10000);

        ConstructionEquipment excavator = new ConstructionEquipment(
                "CON001",
                "VIN333",
                "Yellow",
                120000,
                20.0,
                70,
                2000,
                1500);

        Diesel diesel = new Diesel();
        Gasoline gasoline = new Gasoline();
        Electric electric = new Electric();

        car.drive();
        truck.drive();
        excavator.drive();

        System.out.println("Car fuel type: " + gasoline.getFuelType());
        System.out.println("Truck fuel type: " + diesel.getFuelType());
        System.out.println("Electric vehicle fuel type: " + electric.getFuelType());

        car.refuel();
        truck.refuel();
        excavator.refuel();
    }
}