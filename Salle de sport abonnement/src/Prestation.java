public class Prestation {

    private String code;
    private String nom;
    private double prix;

    public Prestation(String code, String nom, double prix) {
        this.code = code;
        this.nom = nom;
        this.prix = prix;
    }

    public double getPrix() {
        return prix;
    }

    @Override
    public String toString() {
        return code + " " + nom + " " + prix + "€";
    }
}