public class BankAccountTest {
    private static int passed = 0;
    private static int failed = 0;

    public static void main(String[] args) {
        testInitialValues();
        testDeposit();
        testWithdrawal();
        testNegativeSetter();
        testNegativeOpeningBalance();
        testOversizedWithdrawal();
        testInvalidAmounts();
        testFieldsArePrivate();

        System.out.println("\nTest summary: " + passed + " passed, " + failed + " failed.");
        if (failed > 0) throw new AssertionError("One or more tests failed.");
    }

    private static void testInitialValues() {
        BankAccount a = new BankAccount("Ananya", 500);
        check("Getter returns initial balance", a.getBalance() == 500);
        check("Getter returns account holder", a.getAccountHolder().equals("Ananya"));
    }

    private static void testDeposit() {
        BankAccount a = new BankAccount("Rahul", 100);
        a.deposit(50);
        check("Valid deposit increases balance", a.getBalance() == 150);
    }

    private static void testWithdrawal() {
        BankAccount a = new BankAccount("Maya", 200);
        a.withdraw(75);
        check("Valid withdrawal decreases balance", a.getBalance() == 125);
    }

    private static void testNegativeSetter() {
        BankAccount a = new BankAccount("Arun", 100);
        expectException("Negative balance setter is rejected", () -> a.setBalance(-1));
        check("Balance remains non-negative", a.getBalance() >= 0);
    }

    private static void testNegativeOpeningBalance() {
        expectException("Negative opening balance is rejected", () -> new BankAccount("Kiran", -10));
    }

    private static void testOversizedWithdrawal() {
        BankAccount a = new BankAccount("Diya", 40);
        expectException("Withdrawal greater than balance is rejected", () -> a.withdraw(50));
        check("Rejected withdrawal leaves balance unchanged", a.getBalance() == 40);
    }

    private static void testInvalidAmounts() {
        BankAccount a = new BankAccount("Sam", 80);
        expectException("Zero deposit is rejected", () -> a.deposit(0));
        expectException("Negative deposit is rejected", () -> a.deposit(-5));
        expectException("Zero withdrawal is rejected", () -> a.withdraw(0));
        expectException("Negative withdrawal is rejected", () -> a.withdraw(-5));
        check("Invalid transactions preserve non-negative balance", a.getBalance() >= 0);
    }

    private static void testFieldsArePrivate() {
        try {
            boolean balancePrivate = java.lang.reflect.Modifier.isPrivate(
                BankAccount.class.getDeclaredField("balance").getModifiers());
            boolean holderPrivate = java.lang.reflect.Modifier.isPrivate(
                BankAccount.class.getDeclaredField("accountHolder").getModifiers());
            check("balance field is private", balancePrivate);
            check("accountHolder field is private", holderPrivate);
        } catch (NoSuchFieldException e) {
            throw new AssertionError(e);
        }
    }

    private static void expectException(String name, Runnable action) {
        try {
            action.run();
            check(name, false);
        } catch (IllegalArgumentException expected) {
            check(name, true);
        }
    }

    private static void check(String name, boolean condition) {
        if (condition) {
            passed++;
            System.out.println("[PASS] " + name);
        } else {
            failed++;
            System.out.println("[FAIL] " + name);
        }
    }
}
