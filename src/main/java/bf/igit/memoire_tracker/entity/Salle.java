package bf.igit.memoire_tracker.entity;


import jakarta.persistence.*;
import lombok.*;
import java.util.List;

@Entity
@Table(name = "salles")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Salle {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String nom;

    private Integer capacite;

    private String localisation;

    @Column(nullable = false)
    private Boolean disponible = true;

    @OneToMany(mappedBy = "salle")
    private List<Soutenance> soutenances;
}