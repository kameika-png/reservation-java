package reservation.application.validator;

import reservation.application.dto.CreerReservationCommand;

public class CreerReservationValidator {

    public void validate(CreerReservationCommand command) {

        if (command == null) {
            throw new IllegalArgumentException("La commande ne peut pas être null.");
        }

        if (command.salleId() == null) {
            throw new IllegalArgumentException("La salle ne peut pas être null.");
        }

        if (command.reservateur() == null || command.reservateur().isBlank()) {
            throw new IllegalArgumentException("Le réservateur ne peut pas être vide.");
        }

        if (command.debut() == null || command.fin() == null) {
            throw new IllegalArgumentException("Le début et la fin ne peuvent pas être null.");
        }

        if (!command.debut().isBefore(command.fin())) {
            throw new IllegalArgumentException("Le début doit être avant la fin.");
        }
    }
}