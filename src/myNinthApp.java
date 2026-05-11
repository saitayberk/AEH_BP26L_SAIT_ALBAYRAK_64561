public class myNinthApp {

    public static void main(String[] args) {

        Warehouse warehouse = new Warehouse(
                5000,
                "John Smith",
                "john@email.com",
                "+48 111 222 333"
        );

        warehouse.addGoods(3000);
        warehouse.removeGoods(1000);
        warehouse.addGoods(2500);

        warehouse.checkOccupancy();

        warehouse.updateContact(
                "new@email.com",
                "+48 123 456 789"
        );

        warehouse.addGoods(1000);
    }
}

class Warehouse {

    private int warehouseSpace;
    private int occupiedSpace;

    private String ownerName;
    private String ownerEmail;
    private String ownerPhone;

    public Warehouse(int warehouseSpace,
                     String ownerName,
                     String ownerEmail,
                     String ownerPhone) {

        this.warehouseSpace = warehouseSpace;
        this.ownerName = ownerName;
        this.ownerEmail = ownerEmail;
        this.ownerPhone = ownerPhone;

        this.occupiedSpace = 0;
    }

    // GETTERS
    public int getWarehouseSpace() {
        return warehouseSpace;
    }

    public int getOccupiedSpace() {
        return occupiedSpace;
    }

    public String getOwnerName() {
        return ownerName;
    }

    public String getOwnerEmail() {
        return ownerEmail;
    }

    public String getOwnerPhone() {
        return ownerPhone;
    }

    // SETTERS
    public void setOwnerEmail(String ownerEmail) {
        this.ownerEmail = ownerEmail;
    }

    public void setOwnerPhone(String ownerPhone) {
        this.ownerPhone = ownerPhone;
    }

    // ADD GOODS
    public void addGoods(int amount) {

        if (occupiedSpace + amount <= warehouseSpace) {

            occupiedSpace += amount;

            System.out.println("Added " + amount + " units of goods.");
            System.out.println("Remaining warehouse space: "
                    + (warehouseSpace - occupiedSpace) + " units.");

        } else {

            System.out.println("Not enough warehouse space.");
            System.out.println("Remaining warehouse space: "
                    + (warehouseSpace - occupiedSpace) + " units.");
        }
    }

    // REMOVE GOODS
    public void removeGoods(int amount) {

        if (amount <= occupiedSpace) {

            occupiedSpace -= amount;

            System.out.println("Removed " + amount + " units of goods.");
            System.out.println("Remaining warehouse space: "
                    + (warehouseSpace - occupiedSpace) + " units.");

        } else {

            System.out.println("Cannot remove more goods than available.");
        }
    }

    // CHECK OCCUPANCY
    public void checkOccupancy() {

        System.out.println("Occupied warehouse space: "
                + occupiedSpace + " units.");

        System.out.println("Available warehouse space: "
                + (warehouseSpace - occupiedSpace) + " units.");
    }

    // UPDATE CONTACT
    public void updateContact(String email, String phone) {

        ownerEmail = email;
        ownerPhone = phone;

        System.out.println("Owner's contact details updated.");
        System.out.println("New email: " + ownerEmail);
        System.out.println("New phone number: " + ownerPhone);
    }
}