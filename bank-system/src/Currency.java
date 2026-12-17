public enum Currency {
    AMD(5.0),
    USD(2.0),
    RUB(3.0);

    private final double interest;

    Currency(double interest) {
        this.interest = interest;
    }

    public double getInterest() {
        return interest;
    }
}
