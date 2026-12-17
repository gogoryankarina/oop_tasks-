package exercises.polymorphism;

import java.util.ArrayList;
import java.util.List;

public final class Zoo {
    private Zoo() {
    }

    public static String chorus(List<Animal> animals) {
        List<String> sounds = new ArrayList<>();

        for (Animal animal : animals) {
            sounds.add(animal.sound());
        }

        return String.join(", ", sounds);
    }
}
