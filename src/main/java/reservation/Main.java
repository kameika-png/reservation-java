package reservation;

import java.time.LocalDateTime;
import java.util.Optional;

import reservation.domain.Reservation;
import reservation.domain.Salle;
import reservation.domain.StatutReservation;
import reservation.domain.TypeSalle;
import reservation.repository.ReservationRepository;
import reservation.repository.SalleRepository;
import reservation.repository.memory.InMemoryReservationRepository;
import reservation.repository.memory.InMemorySalleRepository;
public class Main {
    public static void main(String[] args) {
        SalleRepository repository = new InMemorySalleRepository();
        ReservationRepository reservationRepo = new InMemoryReservationRepository();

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

        Salle salle1 = new Salle("B12", "Batiment A", 40,TypeSalle.INFORMATIQUE, true);

        Salle salle2 = new Salle("A03", "Batiment B", 30,TypeSalle.REUNION, true);
        
        repository.save(salle1);
        repository.save(salle2);

        Optional <Salle> resultat= repository.findById(salle1.getId());
        if (resultat.isPresent()) {
            System.out.println("Salle trouvée : "+ resultat.get().getNom());
        } else {
            System.out.println("Salle introuvable");
        }

        System.out.println("B12 existe ? " + repository.existsByNom("B12"));

        System.out.println("C25 existe ? " + repository.existsByNom("C25"));
        
        System.out.println("Nombre de salles : " + repository.findAll().size());
        System.out.println(salle1.getId());
        System.out.println(salle2.getId());

        Reservation reservation1 = new Reservation(
            salle1,
            LocalDateTime.of(2026, 12, 18, 9, 0),
            LocalDateTime.of(2026, 12, 18, 11, 0),
            "Ali",
            StatutReservation.EN_ATTENTE
        );

        Reservation reservation2 = new Reservation(
            salle2,
            LocalDateTime.of(2026, 12, 18, 14, 0),
            LocalDateTime.of(2026, 12, 18, 16, 0),
            "Fatou",
            StatutReservation.CONFIRMEE
        );

        Reservation reservation3 = new Reservation(
            salle1,
            LocalDateTime.of(2026, 12, 19, 9, 0),
            LocalDateTime.of(2026, 12, 19, 11, 0),
            "Moussa",
            StatutReservation.EN_ATTENTE
    );

    // Enregistrer les réservations
    reservationRepo.save(reservation1);
    reservationRepo.save(reservation2);
    reservationRepo.save(reservation3);

    // Tester les identifiants
    System.out.println("ID réservation 1 : " + reservation1.getId());
    System.out.println("ID réservation 2 : " + reservation2.getId());
    System.out.println("ID réservation 3 : " + reservation3.getId());

    // Rechercher les réservations de B12
    System.out.println("Réservations de B12 : "
            + reservationRepo.findBySalleId(salle1.getId()).size());

    // Tout récupérer
    System.out.println("Total réservations : "
            + reservationRepo.findAll().size());

    // Supprimer la réservation 2
    reservationRepo.deleteById(2L);

    System.out.println("Total après suppression : "
            + reservationRepo.findAll().size());
        }
}