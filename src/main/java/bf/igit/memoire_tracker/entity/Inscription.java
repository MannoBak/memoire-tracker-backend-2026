package bf.igit.memoire_tracker.entity;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDate;

@Entity
@Table(
        name = "inscriptions",
        uniqueConstraints = @UniqueConstraint(
                columnNames = {"etudiant_id", "niveau_id", "annee_academique"}
        )
)
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Inscription {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "annee_academique", nullable = false)
    private String anneeAcademique;   // Ex: "2023-2024"

    private LocalDate dateInscription;

    //@Enumerated(EnumType.STRING)
    //private Statut statut;
    @Enumerated(EnumType.STRING)
    @Column(length = 20)
    private Statut statut;

    @ManyToOne
    @JoinColumn(name = "etudiant_id", nullable = false)
    private Etudiant etudiant;

    @ManyToOne
    @JoinColumn(name = "niveau_id", nullable = false)
    private Niveau niveau;

    public enum Statut {
        ACTIVE, SUSPENDUE, TERMINEE, ANNULEE;
    }
}