package reservation;

import java.time.LocalDateTime;

import reservation.domain.Reservation;
import reservation.domain.Salle;
import reservation.domain.StatutReservation;
import reservation.domain.TypeSalle;

public class Main {
    public static void main(String[] args) {

        Salle salle = new Salle( 
            "B12",
            "Batiment A",
            40,
            TypeSalle.INFORMATIQUE,
            true
        );
        System.out.println(salle.getNom());
        System.out.println(salle.getBatiment());
        System.out.println(salle.getType());
        System.out.println(salle.isActive());
        System.out.println(salle.getCapacite());
        System.out.println(salle.getId());

        Reservation reservation = new Reservation(
            salle,
            LocalDateTime.of(2026, 12, 16, 9, 0),
            LocalDateTime.of(2026, 12, 16, 11, 0),
            "Ali",
            StatutReservation.EN_ATTENTE
        );

        System.out.println(reservation.getSalle().getNom());
        System.out.println(reservation.getDebut());
        System.out.println(reservation.getFin());
        System.out.println(reservation.getReservateur());
        System.out.println(reservation.getStatut());
        System.out.println("ID réservation : " + reservation.getId());
    }
}