package bf.igit.memoire_tracker.entity;

import jakarta.persistence.*;
import lombok.*;
import java.util.List;

@Entity
@Table(name = "instituts")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Institut {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String code;

    @Column(nullable = false)
    private String nom;

    @Column(columnDefinition = "TEXT")
    private String description;

    private String adresse;
    private String telephone;
    private String email;

    @OneToMany(mappedBy = "institut", cascade = CascadeType.ALL)
    private List<Filiere> filieres;
}