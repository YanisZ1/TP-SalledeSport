import java.util.ArrayList;

public class Reservation {

    Seance seance;
    ArrayList<Prestation> prestations;
    StatutReservation statut;

    public Reservation(Seance s) {
        seance = s;
        prestations = new ArrayList<>();
        statut = StatutReservation.CONFIRMEE;
    }

    public void ajouterPrestation(Prestation p) {
        if(statut == StatutReservation.CONFIRMEE)
            prestations.add(p);
    }

    public double coutPrestations() {
        double total = 0;
        for(int i=0; i<prestations.size(); i++)
            total += prestations.get(i).getPrix();
        return total;
    }

    public void annuler() {
        statut = StatutReservation.ANNULEE;
    }

    @Override
    public String toString() {
        return seance + " " + statut;
    }
}