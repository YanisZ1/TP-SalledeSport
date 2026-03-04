import java.util.ArrayList;

public class SalleDeSport {

    ArrayList<Adherent> adherents;

    public SalleDeSport() {
        adherents = new ArrayList<>();
    }

    public void ajouterAdherent(Adherent a) {
        adherents.add(a);
    }

    public ArrayList<Adherent> adherentsAvecSauna() {
        ArrayList<Adherent> liste = new ArrayList<>();
        for(int i=0;i<adherents.size();i++) {
            if(adherents.get(i).abo.permetAccesSauna())
                liste.add(adherents.get(i));
        }
        return liste;
    }

    public double chiffreAffairesPrestations() {
        double total = 0;
        for(int i=0;i<adherents.size();i++)
            total += adherents.get(i).depensesTotales();
        return total;
    }

    public Adherent trouverAdherent(int id) {
        for(int i=0;i<adherents.size();i++)
            if(adherents.get(i).id == id)
                return adherents.get(i);
        throw new RuntimeException("Adherent non trouvé");
    }
}