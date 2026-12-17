package exercises.inheritance;

import exercises.support.Demo;

public class InheritanceDemo {
    public static void main(String[] args) {
        Demo.title("1. Completed example: Car");

        Car car = new Car("Toyota", 2020, 4);
        Demo.expect("car.getBrand()", "Toyota", car::getBrand);
        Demo.expect("car.getAge(2025)", 5, () -> car.getAge(2025));
        Demo.expect("car.getDoors()", 4, car::getDoors);
        Demo.expect("car.describe()", "Toyota (2020), doors: 4", car::describe);

        Demo.title("2. Exercise 1: Truck");

        Demo.expect("Truck.getBrand()", "Volvo",
                () -> new Truck("Volvo", 2018, 5000).getBrand());

        Demo.expect("Truck.describe()", "Volvo (2018), cargo: 5000 kg",
                () -> new Truck("Volvo", 2018, 5000).describe());

        Demo.expect("Truck.getAge(2025)", 7,
                () -> new Truck("Volvo", 2018, 5000).getAge(2025));

        Demo.title("3. Exercise 2: Motorcycle");

        Demo.expect("Motorcycle.hasSidecar()", true,
                () -> new Motorcycle("Ural", 1980, true).hasSidecar());

        Demo.expect("Motorcycle.describe() without sidecar", "Honda (2020), no sidecar",
                () -> new Motorcycle("Honda", 2020, false).describe());

        Demo.expect("Motorcycle.describe() with sidecar", "Ural (1980), with sidecar",
                () -> new Motorcycle("Ural", 1980, true).describe());

        Demo.title("Questions");

        Demo.line("1. Why must Truck's constructor call super(brand, year)?");
        Demo.line("2. Which methods does Truck inherit from Vehicle?");
        Demo.line("3. Why is super.describe() better than rewriting the same logic?");
    }
}
