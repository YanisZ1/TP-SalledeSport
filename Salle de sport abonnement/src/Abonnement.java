import java.time.LocalDate;

public abstract class Abonnement {

    String ref;
    LocalDate debut;
    int duree;
    double prixMois;

    public Abonnement(String ref, LocalDate debut, int duree, double prixMois) {
        this.ref = ref;
        this.debut = debut;
        this.duree = duree;
        this.prixMois = prixMois;
    }

    public LocalDate dateFin() {
        return debut.plusMonths(duree);
    }

    public double coutTotal() {
        return prixMois * duree;
    }

    public abstract boolean permetAccesSauna();
    public abstract int creditsCoach();

    @Override
    public String toString() {
        return ref + " total=" + coutTotal() + "€";
    }
}