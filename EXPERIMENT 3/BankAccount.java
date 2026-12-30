public class BankAccount {
    private String accountHolder;
    private double balance;

    public BankAccount(String accountHolder, double openingBalance) {
        if (accountHolder == null || accountHolder.trim().isEmpty())
            throw new IllegalArgumentException("Account holder name cannot be empty.");
        if (openingBalance < 0)
            throw new IllegalArgumentException("Opening balance cannot be negative.");
        this.accountHolder = accountHolder;
        this.balance = openingBalance;
    }

    // Accessors
    public String getAccountHolder() { return accountHolder; }
    public double getBalance() { return balance; }

    // Mutators with validation
    public void setAccountHolder(String accountHolder) {
        if (accountHolder == null || accountHolder.trim().isEmpty())
            throw new IllegalArgumentException("Account holder name cannot be empty.");
        this.accountHolder = accountHolder;
    }

    public void setBalance(double newBalance) {
        if (newBalance < 0)
            throw new IllegalArgumentException("Balance cannot be negative.");
        this.balance = newBalance;
    }

    public void deposit(double amount) {
        if (amount <= 0)
            throw new IllegalArgumentException("Deposit amount must be positive.");
        balance += amount;
    }

    public void withdraw(double amount) {
        if (amount <= 0)
            throw new IllegalArgumentException("Withdrawal amount must be positive.");
        if (amount > balance)
            throw new IllegalArgumentException("Insufficient balance.");
        balance -= amount;
    }
}
