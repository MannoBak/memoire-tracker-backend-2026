package bf.igit.memoire_tracker.entity;

import jakarta.persistence.*;
import lombok.*;
import java.util.List;

@Entity
@Table(name = "etudiants")
@PrimaryKeyJoinColumn(name = "user_id")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(callSuper = true)
public class Etudiant extends User {

    @Column(unique = true)
    private String matricule;

  //  @OneToMany(mappedBy = "etudiant", cascade = CascadeType.ALL)
    @OneToMany(mappedBy = "etudiant", cascade = CascadeType.ALL, fetch = FetchType.EAGER)
    private List<Inscription> inscriptions;

   // @OneToMany(mappedBy = "etudiant", cascade = CascadeType.ALL)
    @OneToMany(mappedBy = "etudiant", cascade = CascadeType.ALL, fetch = FetchType.EAGER)
    private List<Memoire> memoires;

}