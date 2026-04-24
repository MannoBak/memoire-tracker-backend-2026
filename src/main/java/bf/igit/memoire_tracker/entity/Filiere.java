package bf.igit.memoire_tracker.entity;

import jakarta.persistence.*;
import lombok.*;
import java.util.List;

@Entity
@Table(name = "filieres")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Filiere {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String code;

    @Column(nullable = false)
    private String intitule;

    @Column(columnDefinition = "TEXT")
    private String description;

    @ManyToOne
    @JoinColumn(name = "institut_id", nullable = false)
    private Institut institut;

    @OneToMany(mappedBy = "filiere", cascade = CascadeType.ALL)
    private List<Niveau> niveaux;

    @Column
    @Enumerated(EnumType.STRING)
    private Cycle cycle;

    public enum Cycle {
        LICENCE,      // L1, L2, L3
        MASTER,       // M1, M2
        INGENIEUR,    // I1, I2, I3
        DOCTORAT      // D1, D2, D3
    }

    // PAS de List<Etudiant> ici — les étudiants passent par Inscription
}