package bf.igit.memoire_tracker.dto.response;

import bf.igit.memoire_tracker.entity.Enseignant;
import lombok.Data;

@Data
public class EnseignantResponse {
    private Long id;
    private String nom;
    private String prenom;
    private String email;
    private String grade;
    private String specialite;
    private int nombreMemoiresEncadres;

    public static EnseignantResponse from(Enseignant e) {
        EnseignantResponse r = new EnseignantResponse();
        r.setId(e.getId());
        r.setNom(e.getNom());
        r.setPrenom(e.getPrenom());
        r.setEmail(e.getEmail());
        r.setGrade(e.getGrade());
        r.setSpecialite(e.getSpecialite());
        r.setNombreMemoiresEncadres(
                e.getMemoiresEncadres() != null ? e.getMemoiresEncadres().size() : 0
        );
        return r;
    }
}