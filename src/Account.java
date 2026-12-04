public abstract class Account {
    private final String accountNumber;
    private final String pin;
    private final String holderName;
    private double balance;
    private int failedAttempts;
    private boolean locked;

    public Account(String accountNumber, String pin, String holderName, double balance) {
        this.accountNumber = accountNumber;
        this.pin = pin;
        this.holderName = holderName;
        this.balance = balance;
        this.failedAttempts = 0;
        this.locked = false;
    }

    public String getAccountNumber() { return accountNumber; }
    public String getHolderName() { return holderName; }
    public double getBalance() { return balance; }
    public boolean isLocked() { return locked; }
    public int getFailedAttempts() { return failedAttempts; }

    public boolean verifyPin(String enteredPin) {
        return pin.equals(enteredPin);
    }

    public void recordFailedAttempt() {
        failedAttempts++;
        if (failedAttempts >= 3) {
            locked = true;
        }
    }

    public void resetFailedAttempts() {
        failedAttempts = 0;
    }

    public abstract boolean canWithdraw(double amount);

    public void withdraw(double amount)
            throws InvalidAmountException, InsufficientFundsException {
        if (amount <= 0 || amount % 100 != 0) {
            throw new InvalidAmountException(
                "Amount must be greater than zero and in multiples of 100."
            );
        }
        if (amount > balance || !canWithdraw(amount)) {
            throw new InsufficientFundsException(
                "Withdrawal denied. Check your balance and account rules."
            );
        }
        balance -= amount;
    }
}
