package bf.igit.memoire_tracker.dto.request;
import lombok.Data;

@Data
public class EtudiantRequest {
    private String nom;
    private String prenom;
    private String email;
    private String motDePasse;
    private String matricule;
}
