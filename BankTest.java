public class BankTest {

    public static void main(String[] args) {

        Account[] accounts = {
            new SavingsAccount(1001, 2000),
            new SavingsAccount(1002, 800),
            new CheckingAccount(1003, 1000)
        };

        for (int i = 1; i <= 5; i++) {
            System.out.println("\nWithdrawal attempt " + i);

            for (Account acc : accounts) {
                acc.withdraw(300);
                System.out.println(acc);
                System.out.printf("Account value: $%.2f%n", acc.value());
            }
        }
    }
}
