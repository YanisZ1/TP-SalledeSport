import java.time.LocalDate;

public class AbonnementPremium extends Abonnement {

    int credits;

    public AbonnementPremium(String r, LocalDate d, int duree, double prix, int credits) {
        super(r,d,duree,prix);
        this.credits = credits;
    }

    @Override
    public boolean permetAccesSauna() {
        return true;
    }

    @Override
    public int creditsCoach() {
        return credits;
    }
}