public class Account {

    private String accountNumber;
    private double availableFunds;

    public Account(String accountNumber, double availableFunds) {
        this.accountNumber = accountNumber;
        this.availableFunds = availableFunds;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public void setAccountNumber(String accountNumber) {
        this.accountNumber = accountNumber;
    }

    public double getAvailableFunds() {
        return availableFunds;
    }

    public void setAvailableFunds(double availableFunds) {
        this.availableFunds = availableFunds;
    }

    public void credit(double amount) {
        availableFunds += amount;
        System.out.println("Deposit of PLN " + amount +
                " was made. New balance PLN " + availableFunds);
    }

    public void debit(double amount) {

        if (amount <= availableFunds) {

            availableFunds -= amount;

            System.out.println("Withdrew PLN " + amount +
                    " from the account. Remaining balance = PLN "
                    + availableFunds);

        } else {

            System.out.println("Insufficient funds. You have PLN "
                    + availableFunds + " in your account.");
        }
    }
}