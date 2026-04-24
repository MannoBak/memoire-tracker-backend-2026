package bf.igit.memoire_tracker.entity;


import jakarta.persistence.*;
import lombok.*;
import java.util.List;

@Entity
@Table(name = "enseignants")
@PrimaryKeyJoinColumn(name = "user_id")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(callSuper = true)
public class Enseignant extends User {

    private String grade;
    private String specialite;

   // @OneToMany(mappedBy = "encadrant")
    @OneToMany(mappedBy = "encadrant", fetch = FetchType.EAGER)
    private List<Memoire> memoiresEncadres;
}