
package exercises.copying;

import exercises.support.Demo;

public class CopyingDemo {

    public static void main(String[] args) {
        Demo.title("1. Completed example: shallow copy");

        Person original = new Person("Ani", new City("Yerevan", 1_100_000));
        Person shallow = original.shallowCopy();

        Demo.expect("shallow != original", true, () -> shallow != original);
        Demo.expect("shallow.getCity() == original.getCity()", true,
                () -> shallow.getCity() == original.getCity());

        shallow.getCity().setName("CHANGED");

        Demo.expect("original.getCity().getName()", "CHANGED",
                () -> original.getCity().getName());

        Demo.line("Both Person objects share the same City object.");

        Demo.title("2. City.copy and Person.deepCopy");

        Demo.expect("City.copy().toString()", "Vanadzor (80000)",
                () -> new City("Vanadzor", 80_000).copy().toString());

        Demo.expect("deepCopy().getCity() != original.getCity()", true, () -> {
            Person p = new Person("Ani", new City("Yerevan", 1_100_000));
            return p.deepCopy().getCity() != p.getCity();
        });

        Demo.expect("Original city remains unchanged after deep copy modification", "Yerevan", () -> {
            Person p = new Person("Ani", new City("Yerevan", 1_100_000));
            Person copy = p.deepCopy();

            copy.getCity().setName("CHANGED");

            return p.getCity().getName();
        });

        Demo.title("3. Independence proof");

        Demo.expect("copyIsIndependent(person)", true,
                () -> CopyTools.copyIsIndependent(
                        new Person("Ani", new City("Yerevan", 1_100_000))
                ));

        Demo.title("Questions");

        Demo.line("1. Why does changing the City in a shallow copy affect the original?");
        Demo.line("2. Why does String name not require a deep copy?");
        Demo.line("3. Why do mutable objects require special attention when copying?");
    }
}
