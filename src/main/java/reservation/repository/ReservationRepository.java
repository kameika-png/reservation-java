package reservation.repository;

import reservation.domain.Reservation;
import java.util.List;
import java.util.Optional;

public interface ReservationRepository {
    
    Reservation save(Reservation reservation);

    Optional<Reservation> findById(Long id);

    List<Reservation> findAll();

    List<Reservation> findBySalleId(Long salleId);

    void deleteById(Long id);
}
