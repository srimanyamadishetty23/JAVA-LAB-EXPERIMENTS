# BankAccount — Encapsulation and Non-negative Balance Invariant

## Aim
Create a BankAccount class with private fields and validated accessors/mutators. Test that public operations cannot make the balance negative.

## Files
- `BankAccount.java` — class implementation.
- `BankAccountTest.java` — standalone tests; no external library required.
- `run_windows.bat` — compiles and runs the tests on Windows.

## Requirements
Install a Java JDK. Check it with:

```bash
java -version
javac -version
```

## Compile and run

```bash
javac BankAccount.java BankAccountTest.java
java BankAccountTest
```

Alternatively, double-click `run_windows.bat`.

## Invariant
The invariant is `balance >= 0`. The balance field is private. The constructor and `setBalance` reject negative values. Deposits and withdrawals must be positive, and withdrawals cannot exceed the current balance. Rejected operations leave the balance unchanged.

The test program checks valid transactions, negative values, excessive withdrawals, and private field visibility. Reflection is used only to inspect field modifiers, not to change the fields.

## Expected result
All tests should pass, ending with:

```text
Test summary: 16 passed, 0 failed.
```

## Conclusion
Encapsulation and validation protect the account balance from becoming negative through the class's public interface.
