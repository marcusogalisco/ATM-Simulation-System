# UML Class Diagram

Paste the Mermaid diagram below into a Mermaid-compatible Markdown viewer, or use it as a guide to draw `UML-Class-Diagram.png`.

```mermaid
classDiagram
    class Account {
        <<abstract>>
        -String accountNumber
        -String pin
        -String holderName
        -double balance
        -int failedAttempts
        -boolean locked
        +getAccountNumber() String
        +getHolderName() String
        +getBalance() double
        +verifyPin(String) boolean
        +recordFailedAttempt() void
        +isLocked() boolean
        +canWithdraw(double) boolean*
        +withdraw(double) void
    }

    class SavingsAccount {
        -double minimumBalance
        +getMinimumBalance() double
        +canWithdraw(double) boolean
    }

    class CheckingAccount {
        +canWithdraw(double) boolean
    }

    class ATM {
        -List~Account~ accounts
        -Scanner scanner
        -Account currentAccount
        +addAccount(Account) void
        +login() boolean
        +showMenu() void
    }

    class Main {
        +main(String[]) void
    }

    class InvalidAmountException
    class InsufficientFundsException

    Account <|-- SavingsAccount
    Account <|-- CheckingAccount
    ATM o-- Account
    Main ..> ATM
    Account ..> InvalidAmountException
    Account ..> InsufficientFundsException
```
