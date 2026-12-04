public class SavingsAccount extends Account {
    private final double minimumBalance;

    public SavingsAccount(String accountNumber, String pin, String holderName,
                          double balance, double minimumBalance) {
        super(accountNumber, pin, holderName, balance);
        this.minimumBalance = minimumBalance;
    }

    public double getMinimumBalance() {
        return minimumBalance;
    }

    @Override
    public boolean canWithdraw(double amount) {
        return getBalance() - amount >= minimumBalance;
    }
}
