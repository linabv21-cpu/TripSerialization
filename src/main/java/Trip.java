import com.fasterxml.jackson.annotation.JsonIgnore;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.time.LocalDateTime;

public class Trip implements Serializable {
    private static final long serialVersionUID = 1L;

    private int id;
    private Destination destination;
    private User traveler;
    private LocalDateTime startDate;

    @JsonIgnore
    private transient LocalDateTime creationTime;

    public Trip() {
    }

    public Trip(int id, Destination destination, User traveler, LocalDateTime startDate) {
        this.id = id;
        this.destination = destination;
        this.traveler = traveler;
        this.startDate = startDate;
        this.creationTime = LocalDateTime.now();
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public Destination getDestination() {
        return destination;
    }

    public void setDestination(Destination destination) {
        this.destination = destination;
    }

    public User getTraveler() {
        return traveler;
    }

    public void setTraveler(User traveler) {
        this.traveler = traveler;
    }

    public LocalDateTime getStartDate() {
        return startDate;
    }

    public void setStartDate(LocalDateTime startDate) {
        this.startDate = startDate;
    }

    @JsonIgnore
    public LocalDateTime getCreationTime() {
        return creationTime;
    }

    // кастомная логика сохранения объекта
    private void writeObject(ObjectOutputStream out) throws IOException {
        out.defaultWriteObject();
        System.out.println("Сериализация Trip #" + id + " в бинарный формат");
    }

    // кастомная логика восстановления объекта
    private void readObject(ObjectInputStream in) throws IOException, ClassNotFoundException {
        in.defaultReadObject();
        this.creationTime = LocalDateTime.now();
        System.out.println("Десериализация Trip #" + id + ", creationTime восстановлен как текущее время");
    }

    @Override
    public String toString() {
        return "Trip #" + id + " -> " + destination + ", участник: " + traveler
                + ", дата: " + startDate;
    }
}