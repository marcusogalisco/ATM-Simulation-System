public class CheckingAccount extends Account {
    public CheckingAccount(String accountNumber, String pin, String holderName,
                           double balance) {
        super(accountNumber, pin, holderName, balance);
    }

    @Override
    public boolean canWithdraw(double amount) {
        return amount > 0 && amount <= getBalance();
    }
}
