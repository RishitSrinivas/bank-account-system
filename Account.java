import java.time.LocalDate;

public abstract class Account {
    private int id;
    protected double balance;
    protected static double annualInterestRate = 3.0;
    protected LocalDate dateCreated;

    public Account(int id, double balance) {
        this.id = id;
        this.balance = balance;
        this.dateCreated = LocalDate.now();
    }

    public void withdraw(double amount) {
        if (amount <= balance && amount > 0) {
            balance -= amount;
        } else {
            System.out.println("Insufficient funds or invalid withdraw amount.");
        }
    }

    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
        } else {
            System.out.println("Deposit amount must be greater than 0.");
        }
    }

    public int getId() {
        return id;
    }

    public double getBalance() {
        return balance;
    }

    public LocalDate getDateCreated() {
        return dateCreated;
    }

    public abstract double value();

    @Override
    public String toString() {
        return String.format(
            "Account #%d | Balance: $%.2f | Interest Rate: %.1f%%",
            id, balance, annualInterestRate
        );
    }
}
