package exercises.encapsulation;

public class BankAccount {
    private final String owner;
    private long balanceCents;

    public BankAccount(String owner, long initialBalanceCents) {
        this.owner = owner;
        this.balanceCents = initialBalanceCents;
    }

    public void deposit(long amountCents) {
        if (amountCents <= 0) {
            throw new IllegalArgumentException("Amount must be positive");
        }

        balanceCents += amountCents;
    }

    public void withdraw(long amountCents) {
        if (amountCents <= 0) {
            throw new IllegalArgumentException("Amount must be positive");
        }

        if (amountCents > balanceCents) {
            throw new IllegalStateException("Insufficient funds");
        }

        balanceCents -= amountCents;
    }

    public String getOwner() {
        return owner;
    }

    public long getBalanceCents() {
        return balanceCents;
    }
}
