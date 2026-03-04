import java.time.LocalDate;
import java.time.LocalDateTime;

public class Main {

    public static void main(String[] args) {

        Prestation sauna = new Prestation("SAUNA","Sauna",5);
        Prestation coach = new Prestation("COACH","Coach",25);
        Prestation serviette = new Prestation("SERVIETTE","Serviette",2);

        Seance s1 = new Seance(1,"BodyPump",LocalDateTime.now().plusDays(1),20);
        Seance s2 = new Seance(2,"Yoga",LocalDateTime.now().plusDays(2),15);

        Abonnement ab1 = new AbonnementBasic("B1",LocalDate.now(),6,30);
        Abonnement ab2 = new AbonnementPremium("P1",LocalDate.now(),12,50,5);

        Adherent a1 = new Adherent(1,"Alice",ab1);
        Adherent a2 = new Adherent(2,"Bob",ab2);

        a1.reserver(s1);
        a2.reserver(s2);

        a1.reservationsFutures().get(0).ajouterPrestation(serviette);
        a2.reservationsFutures().get(0).ajouterPrestation(sauna);
        a2.reservationsFutures().get(0).ajouterPrestation(coach);

        SalleDeSport salle = new SalleDeSport();
        salle.ajouterAdherent(a1);
        salle.ajouterAdherent(a2);

        System.out.println(a1);
        System.out.println(a2);
        System.out.println("Acces sauna : " + salle.adherentsAvecSauna());
        System.out.println("Chiffre d'affaires : " + salle.chiffreAffairesPrestations() + "€");
    }
}