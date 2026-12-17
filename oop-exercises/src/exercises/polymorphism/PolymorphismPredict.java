package exercises.polymorphism;

public final class PolymorphismPredict {
    private PolymorphismPredict() {
    }

    public static String feed(Animal animal) {
        return "feed(Animal)";
    }

    public static String feed(Dog dog) {
        return "feed(Dog)";
    }
}
