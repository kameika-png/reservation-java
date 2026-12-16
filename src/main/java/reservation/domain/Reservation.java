package reservation.domain;

import java.time.LocalDateTime;
import lombok.Getter;

@Getter

public final class Reservation extends AbstractEntity {
    private Salle salle;
    private LocalDateTime debut;
    private LocalDateTime fin;
    private String reservateur;
    private StatutReservation statut;

    public Reservation(Salle salle, LocalDateTime debut, LocalDateTime fin, String reservateur, StatutReservation statut){
        this.salle = salle;
        this.debut = debut;
        this.fin = fin;
        this.reservateur = reservateur;
        this.statut = statut;
    }
}
