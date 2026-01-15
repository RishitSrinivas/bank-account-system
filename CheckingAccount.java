public class CheckingAccount extends Account {

    public CheckingAccount(int id, double balance) {
        super(id, balance);
    }

    @Override
    public double value() {
        return balance;
    }

    @Override
    public void withdraw(double amount) {
        if (amount > 0) {
            super.withdraw(amount);
            System.out.println("Checking account withdrawal processed.");
        }
    }
}
