public class BankAccountTransaction implements Transaction {

    @Override
    public void deposit(Account account, double amount) throws BankTransactionException {
        if (!(account instanceof BankAccount)) {
            throw new BankTransactionException("Account must be a BankAccount");
        }

        if (amount <= 0) {
            throw new BankTransactionException("Amount must be positive");
        }

        BankAccount bankAccount = (BankAccount) account;

        if (bankAccount.getBankAccountType() != BankAccountType.DEBIT) {
            throw new BankTransactionException("Deposit is allowed only for DEBIT accounts");
        }

        bankAccount.setBalance(bankAccount.getBalance() + amount);
    }

    @Override
    public void withdraw(Account account, double amount)
            throws BankTransactionException, InsufficientFundsException {

        if (!(account instanceof BankAccount)) {
            throw new BankTransactionException("Account must be a BankAccount");
        }

        if (amount <= 0) {
            throw new BankTransactionException("Amount must be positive");
        }

        BankAccount bankAccount = (BankAccount) account;

        if (bankAccount.getBankAccountType() != BankAccountType.CREDIT) {
            throw new BankTransactionException("Withdrawal is allowed only for CREDIT accounts");
        }

        if (bankAccount.getBalance() < amount) {
            throw new InsufficientFundsException("Insufficient funds");
        }

        bankAccount.setBalance(bankAccount.getBalance() - amount);
    }

    @Override
    public void transfer(Account fromAccount, Account toAccount, double amount)
            throws BankTransactionException, InsufficientFundsException {

        if (!(fromAccount instanceof BankAccount) || !(toAccount instanceof BankAccount)) {
            throw new BankTransactionException("Both accounts must be BankAccount objects");
        }

        if (amount <= 0) {
            throw new BankTransactionException("Amount must be positive");
        }

        BankAccount source = (BankAccount) fromAccount;
        BankAccount target = (BankAccount) toAccount;

        if (source.getBankAccountType() != BankAccountType.DEBIT ||
                target.getBankAccountType() != BankAccountType.CREDIT) {
            throw new BankTransactionException("Transfer must be from DEBIT to CREDIT account");
        }

        if (source.getBalance() < amount) {
            throw new InsufficientFundsException("Insufficient funds");
        }

        source.setBalance(source.getBalance() - amount);
        target.setBalance(target.getBalance() + amount);
    }

    @Override
    public double checkBalance(Account account) throws BankTransactionException {
        if (!(account instanceof BankAccount)) {
            throw new BankTransactionException("Account must be a BankAccount");
        }

        return account.getBalance();
    }
}
