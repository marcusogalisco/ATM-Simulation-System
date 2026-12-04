import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class ATM {
    private final List<Account> accounts = new ArrayList<>();
    private final Scanner scanner;
    private Account currentAccount;

    public ATM(Scanner scanner) {
        this.scanner = scanner;
    }

    public void addAccount(Account account) {
        accounts.add(account);
    }

    public boolean login() {
        System.out.println("================================");
        System.out.println("       ATM SIMULATION SYSTEM");
        System.out.println("================================");

        int attempts = 0;
        while (attempts < 3) {
            System.out.print("Enter account number: ");
            String accountNumber = scanner.nextLine().trim();
            Account account = findAccount(accountNumber);

            if (account == null) {
                attempts++;
                System.out.println("Account not found. Attempts remaining: " + (3 - attempts));
                continue;
            }

            if (account.isLocked()) {
                System.out.println("This account is locked. Please contact the bank.");
                return false;
            }

            System.out.print("Enter PIN: ");
            String pin = scanner.nextLine().trim();

            if (account.verifyPin(pin)) {
                account.resetFailedAttempts();
                currentAccount = account;
                System.out.println("Login successful. Welcome, " + account.getHolderName() + "!");
                return true;
            }

            account.recordFailedAttempt();
            attempts++;
            if (account.isLocked()) {
                System.out.println("Account locked after 3 incorrect PIN attempts.");
                return false;
            }
            System.out.println("Incorrect PIN. Attempts remaining: " + (3 - attempts));
        }

        System.out.println("Too many failed login attempts. Program ending.");
        return false;
    }

    private Account findAccount(String accountNumber) {
        for (Account account : accounts) {
            if (account.getAccountNumber().equals(accountNumber)) {
                return account;
            }
        }
        return null;
    }

    public void showMenu() {
        if (currentAccount == null) return;

        boolean running = true;
        while (running) {
            System.out.println("\n---------- MAIN MENU ----------");
            System.out.println("1. Check Balance");
            System.out.println("2. Withdraw");
            System.out.println("3. Exit");
            System.out.print("Choose an option: ");
            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1":
                    checkBalance();
                    break;
                case "2":
                    processWithdrawal();
                    break;
                case "3":
                    logout();
                    running = false;
                    break;
                default:
                    System.out.println("Invalid choice. Please enter 1, 2, or 3.");
            }
        }
    }

    private void checkBalance() {
        System.out.printf("Current balance: PHP %.2f%n", currentAccount.getBalance());
    }

    private void processWithdrawal() {
        System.out.print("Enter withdrawal amount (multiples of PHP 100): ");
        String rawAmount = scanner.nextLine().trim();

        try {
            double amount = Double.parseDouble(rawAmount);
            currentAccount.withdraw(amount);
            System.out.printf("Withdrawal successful. New balance: PHP %.2f%n",
                              currentAccount.getBalance());
        } catch (NumberFormatException e) {
            System.out.println("Invalid input. Please enter a numeric amount.");
        } catch (InvalidAmountException | InsufficientFundsException e) {
            System.out.println(e.getMessage());
        }
    }

    private void logout() {
        System.out.println("Thank you for using the ATM Simulation System. Goodbye!");
        currentAccount = null;
    }
}
