# ATM Simulation System — Test Cases

Use only the sample accounts included in `Main.java`. These are fictional demo credentials.

| ID | Test | Expected result |
|---|---|---|
| TC-01 | Login with account `1001001` and PIN `1234` | Login succeeds |
| TC-02 | Enter an incorrect PIN three times for a known account | Account becomes locked |
| TC-03 | Choose Check Balance | Current balance is displayed |
| TC-04 | Withdraw `1000` from the savings demo account | Withdrawal succeeds; balance becomes PHP 4,000.00 |
| TC-05 | Withdraw `0` or a negative amount | Invalid amount message |
| TC-06 | Withdraw `150` | Invalid amount message because it is not a multiple of 100 |
| TC-07 | Withdraw more than the available balance | Withdrawal is denied |
| TC-08 | Enter letters as the withdrawal amount | Numeric-input error message; program continues |
| TC-09 | Enter an invalid menu choice | Invalid-choice message |
| TC-10 | Choose Exit | Goodbye message and program ends |

**Note:** The savings account must retain its PHP 500.00 minimum balance. Account data is stored in memory and resets when the program closes.
