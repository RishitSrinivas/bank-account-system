import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class SavingsAccount extends Account {

    private static final double MIN_BALANCE = 300.0;
    private static final int WITHDRAWAL_LIMIT = 3;
    private int withdrawalCount = 0;

    public SavingsAccount(int id, double balance) {
        super(id, balance);
    }

    @Override
    public double value() {
        long months = ChronoUnit.MONTHS.between(dateCreated, LocalDate.now());
        double monthlyInterest = (annualInterestRate / 100) / 12;
        return balance + (balance * monthlyInterest * months);
    }

    @Override
    public void withdraw(double amount) {
        if (withdrawalCount >= WITHDRAWAL_LIMIT) {
            System.out.println("Monthly withdrawal limit reached.");
            return;
        }

        if (balance - amount < MIN_BALANCE) {
            System.out.println("Withdrawal denied: minimum balance requirement.");
            return;
        }

        super.withdraw(amount);
        withdrawalCount++;
        System.out.println("Savings account withdrawal processed.");
    }
}
