package bf.igit.memoire_tracker.entity;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDate;
import java.util.List;

@Entity
@Table(name = "memoires")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Memoire {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String titre;

    @Column(columnDefinition = "TEXT")
    private String description;

    private String motsCles;

    private String anneeAcademique;

    private String thematique;

    @Column(columnDefinition = "TEXT")
    private String resume;

    private LocalDate dateSoumission;

    @Enumerated(EnumType.STRING)
    private Statut statut;

    private String urlPdf;

    @ManyToOne
    @JoinColumn(name = "etudiant_id")
    private Etudiant etudiant;

    @ManyToOne
    @JoinColumn(name = "encadrant_id")
    private Enseignant encadrant;

    @OneToOne(mappedBy = "memoire", cascade = CascadeType.ALL)
    private Soutenance soutenance;

    public enum Statut {
        SOUMIS, EN_VALIDATION, VALIDE, REJETE, ARCHIVE
    }
}