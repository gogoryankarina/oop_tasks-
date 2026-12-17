package exercises.encapsulation;

public final class AccountTools {

    private AccountTools() {
    }

    public static void transfer(BankAccount from, BankAccount to, long amountCents) {
        from.withdraw(amountCents);
        to.deposit(amountCents);
    }
}
