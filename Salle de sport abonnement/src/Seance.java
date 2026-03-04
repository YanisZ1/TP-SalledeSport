import java.time.LocalDateTime;

public class Seance {

    int id;
    String nom;
    LocalDateTime date;
    int capacite;

    public Seance(int id, String nom, LocalDateTime date, int capacite) {
        this.id = id;
        this.nom = nom;
        this.date = date;
        this.capacite = capacite;
    }

    public LocalDateTime getDate() {
        return date;
    }

    @Override
    public String toString() {
        return nom + " " + date;
    }
}