import java.time.LocalDate;

public class AbonnementBasic extends Abonnement {

    public AbonnementBasic(String r, LocalDate d, int duree, double prix) {
        super(r,d,duree,prix);
    }

    @Override
    public boolean permetAccesSauna() {
        return false;
    }

    @Override
    public int creditsCoach() {
        return 0;
    }
}