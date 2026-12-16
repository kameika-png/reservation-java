package reservation.domain;
import lombok.Getter;

@Getter

public class Salle extends AbstractEntity {
    private String nom;
    private String batiment;
    private int capacite;
    private TypeSalle type;
    private boolean active;

    public Salle(String nom, String batiment, int capacite, TypeSalle type, boolean active) {
        if (capacite <= 0) {
            throw new IllegalArgumentException("La capacité doit être supérieure à zéro.");
        }
        this.nom = nom;
        this.batiment = batiment;
        this.capacite = capacite;
        this.type = type;
        this.active = active;
    }
}
