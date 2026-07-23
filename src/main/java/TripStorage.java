import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;

import java.io.*;
import java.util.List;

public class TripStorage {

    // сохранение в бинарный файл
    public static void saveBinary(List<Trip> trips, String filename) throws IOException {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(filename))) {
            oos.writeObject(trips);
        }
    }

    // чтение из бинарного файла
    @SuppressWarnings("unchecked")
    public static List<Trip> loadBinary(String filename) throws IOException, ClassNotFoundException {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(filename))) {
            return (List<Trip>) ois.readObject();
        }
    }

    // сохранение в JSON
    public static void saveJson(List<Trip> trips, String filename) throws IOException {
        ObjectMapper mapper = new ObjectMapper();
        mapper.registerModule(new JavaTimeModule());
        mapper.writerWithDefaultPrettyPrinter().writeValue(new File(filename), trips);
    }

    // чтение из JSON
    public static List<Trip> loadJson(String filename) throws IOException {
        ObjectMapper mapper = new ObjectMapper();
        mapper.registerModule(new JavaTimeModule());
        return mapper.readValue(new File(filename),
                mapper.getTypeFactory().constructCollectionType(List.class, Trip.class));
    }
}