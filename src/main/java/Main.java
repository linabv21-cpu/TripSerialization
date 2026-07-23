import java.io.IOException;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) throws IOException, ClassNotFoundException {

        Destination paris = new Destination("Париж", "Франция");
        Destination rome = new Destination("Рим", "Италия");

        User alice = new User("Алиса", "alice@mail.com");
        User bob = new User("Боб", "bob@mail.com");

        List<Trip> trips = new ArrayList<>();
        trips.add(new Trip(1, paris, alice, LocalDateTime.of(2026, 8, 1, 10, 0)));
        trips.add(new Trip(2, rome, bob, LocalDateTime.of(2026, 9, 15, 14, 30)));

        System.out.println("Исходный список поездок:");
        for (Trip trip : trips) {
            System.out.println(trip);
            System.out.println("  creationTime: " + trip.getCreationTime());
        }

        // --- бинарная сериализация ---
        System.out.println();
        System.out.println("Бинарная сериализация");
        TripStorage.saveBinary(trips, "trips.ser");
        System.out.println("Сохранено в trips.ser");

        List<Trip> loadedFromBinary = TripStorage.loadBinary("trips.ser");
        System.out.println("Восстановлено из trips.ser:");
        for (Trip trip : loadedFromBinary) {
            System.out.println(trip);
            System.out.println("  creationTime: " + trip.getCreationTime());
        }

        // --- JSON сериализация ---
        System.out.println();
        System.out.println("JSON сериализация (Jackson)");
        TripStorage.saveJson(trips, "trips.json");
        System.out.println("Сохранено в trips.json");

        List<Trip> loadedFromJson = TripStorage.loadJson("trips.json");
        System.out.println("Восстановлено из trips.json:");
        for (Trip trip : loadedFromJson) {
            System.out.println(trip);
            System.out.println("  creationTime: " + trip.getCreationTime());
        }
    }
}