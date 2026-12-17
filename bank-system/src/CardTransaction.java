public class CardTransaction implements Transaction {

    @Override
    public void deposit(Account account, double amount) throws BankTransactionException {
        if (!(account instanceof CardAccount)) {
            throw new BankTransactionException("Account must be a CardAccount");
        }

        if (amount <= 0) {
            throw new BankTransactionException("Amount must be positive");
        }

        CardAccount cardAccount = (CardAccount) account;

        if (cardAccount.getCardStatus() == CardStatus.BLOCKED) {
            throw new BankTransactionException("Card is blocked");
        }

        cardAccount.setBalance(cardAccount.getBalance() + amount);
    }

    @Override
    public void withdraw(Account account, double amount)
            throws BankTransactionException, InsufficientFundsException {

        if (!(account instanceof CardAccount)) {
            throw new BankTransactionException("Account must be a CardAccount");
        }

        if (amount <= 0) {
            throw new BankTransactionException("Amount must be positive");
        }

        CardAccount cardAccount = (CardAccount) account;

        if (cardAccount.getCardStatus() == CardStatus.BLOCKED) {
            throw new BankTransactionException("Card is blocked");
        }

        if (cardAccount.getBalance() < amount) {
            throw new InsufficientFundsException("Insufficient funds");
        }

        cardAccount.setBalance(cardAccount.getBalance() - amount);
    }

    @Override
    public void transfer(Account fromAccount, Account toAccount, double amount)
            throws BankTransactionException, InsufficientFundsException {

        if (!(fromAccount instanceof CardAccount) || !(toAccount instanceof CardAccount)) {
            throw new BankTransactionException("Both accounts must be CardAccount objects");
        }

        if (amount <= 0) {
            throw new BankTransactionException("Amount must be positive");
        }

        CardAccount source = (CardAccount) fromAccount;
        CardAccount target = (CardAccount) toAccount;

        if (source.getCardStatus() == CardStatus.BLOCKED) {
            throw new BankTransactionException("Source card is blocked");
        }

        if (target.getCardStatus() == CardStatus.BLOCKED) {
            throw new BankTransactionException("Target card is blocked");
        }

        if (source.getBalance() < amount) {
            throw new InsufficientFundsException("Insufficient funds");
        }

        source.setBalance(source.getBalance() - amount);
        target.setBalance(target.getBalance() + amount);
    }

    @Override
    public double checkBalance(Account account) throws BankTransactionException {
        if (!(account instanceof CardAccount)) {
            throw new BankTransactionException("Account must be a CardAccount");
        }

        return account.getBalance();
    }

    public void blockCard(CardAccount cardAccount) {
        cardAccount.setCardStatus(CardStatus.BLOCKED);
    }
}
