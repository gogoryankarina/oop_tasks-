package exercises.relationships;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public final class OwnershipReference {
    private OwnershipReference() {
    }

    public static class Car {
        private final String plate;

        public Car(String plate) {
            this.plate = plate;
        }

        public String getPlate() {
            return plate;
        }
    }

    public static class Garage {
        private final List<Car> cars = new ArrayList<>();

        public void park(Car car) {
            cars.add(car);
        }

        public boolean leave(Car car) {
            return cars.remove(car);
        }

        public int size() {
            return cars.size();
        }
    }

    public static class Room {
        private final String name;

        Room(String name) {
            this.name = name;
        }

        public String getName() {
            return name;
        }
    }

    public static class House {
        private final List<Room> rooms = new ArrayList<>();

        public void addRoom(String name) {
            rooms.add(new Room(name));
        }

        public List<Room> getRooms() {
            return Collections.unmodifiableList(rooms);
        }
    }
}
