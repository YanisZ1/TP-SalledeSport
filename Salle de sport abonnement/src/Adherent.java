import java.util.ArrayList;
import java.util.List;
import java.time.LocalDateTime;

public class Adherent {

    int id;
    String nom;
    Abonnement abo;
    ArrayList<Reservation> resas;

    public Adherent(int id, String nom, Abonnement abo) {
        this.id = id;
        this.nom = nom;
        this.abo = abo;
        resas = new ArrayList<>();
    }

    public void reserver(Seance s) {
        resas.add(new Reservation(s));
    }

    public double depensesTotales() {
        double total = 0;
        for(int i=0;i<resas.size();i++) {
            if(resas.get(i).statut == StatutReservation.CONFIRMEE)
                total += resas.get(i).coutPrestations();
        }
        return total;
    }

    public List<Reservation> reservationsFutures() {
        ArrayList<Reservation> futur = new ArrayList<>();
        for(int i=0;i<resas.size();i++) {
            if(resas.get(i).seance.getDate().isAfter(LocalDateTime.now()))
                futur.add(resas.get(i));
        }
        return futur;
    }

    @Override
    public String toString() {
        return id + " " + nom + " " + abo;
    }
}