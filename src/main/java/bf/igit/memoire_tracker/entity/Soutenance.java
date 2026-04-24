package bf.igit.memoire_tracker.entity;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "soutenances")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Soutenance {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private LocalDateTime dateHeure;

    private Double noteFinale;

    @ManyToOne
    @JoinColumn(name = "salle_id")
    private Salle salle;

    @OneToOne
    @JoinColumn(name = "memoire_id")
    private Memoire memoire;

    @ManyToMany
    @JoinTable(
            name = "soutenance_jury",
            joinColumns = @JoinColumn(name = "soutenance_id"),
            inverseJoinColumns = @JoinColumn(name = "jury_id")
    )
    private List<Jury> membres;
}