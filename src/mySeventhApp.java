public class mySeventhApp {
    public static void main(String[] args) {

        Account account = new Account("123456", 1000.0);

        account.debit(900.0);
        account.credit(250.0);
        account.debit(50.0);
        account.debit(400.0);
    }
}