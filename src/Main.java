import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ATM atm = new ATM(scanner);

        // Demo accounts only. Do not use real banking credentials.
        atm.addAccount(new SavingsAccount("1001001", "1234", "Alex Santos", 5000.00, 500.00));
        atm.addAccount(new CheckingAccount("2002002", "5678", "Jamie Reyes", 8000.00));

        if (atm.login()) {
            atm.showMenu();
        }

        scanner.close();
    }
}
