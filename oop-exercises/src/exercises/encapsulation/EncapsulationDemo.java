package exercises.encapsulation;

import exercises.support.Demo;

public class EncapsulationDemo {

    public static void main(String[] args) {
        Demo.title("1. Completed example: Thermostat");

        Thermostat thermostat = new Thermostat(20);

        Demo.expect("getTargetTemperature()", 20, thermostat::getTargetTemperature);
        Demo.expectThrows("setTargetTemperature(99)", IllegalArgumentException.class,
                () -> thermostat.setTargetTemperature(99));
        Demo.expect("Temperature after invalid value", 20,
                thermostat::getTargetTemperature);

        Demo.title("2. BankAccount: deposit and withdraw");

        Demo.expect("deposit(250) -> balance", 1250L, () -> {
            BankAccount account = new BankAccount("Ani", 1000);
            account.deposit(250);
            return account.getBalanceCents();
        });

        Demo.expect("withdraw(300) -> balance", 700L, () -> {
            BankAccount account = new BankAccount("Ani", 1000);
            account.withdraw(300);
            return account.getBalanceCents();
        });

        Demo.expectThrows("deposit(-5)", IllegalArgumentException.class,
                () -> new BankAccount("Ani", 1000).deposit(-5));

        Demo.expectThrows("withdraw(1001)", IllegalStateException.class,
                () -> new BankAccount("Ani", 1000).withdraw(1001));

        Demo.title("3. Account transfer");

        Demo.expect("Transfer 400 from account A to account B", "600/450", () -> {
            BankAccount a = new BankAccount("A", 1000);
            BankAccount b = new BankAccount("B", 50);

            AccountTools.transfer(a, b, 400);

            return a.getBalanceCents() + "/" + b.getBalanceCents();
        });

        Demo.title("Questions");

        Demo.line("1. Why are fields private?");
        Demo.line("2. Why use long instead of double for money?");
        Demo.line("3. Why should invalid operations throw exceptions without changing state?");
    }
}
