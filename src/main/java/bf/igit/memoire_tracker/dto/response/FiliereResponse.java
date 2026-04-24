package bf.igit.memoire_tracker.dto.response;

import bf.igit.memoire_tracker.entity.Filiere;
import lombok.Data;

@Data
public class FiliereResponse {
    private Long id;
    private String code;
    private String intitule;
    private String description;
    private Long institutId;
    private String institutNom;
    private int nombreNiveaux;
    private String cycle;


    public static FiliereResponse from(Filiere f) {
        FiliereResponse r = new FiliereResponse();
        r.setId(f.getId());
        r.setCode(f.getCode());
        r.setIntitule(f.getIntitule());
        r.setDescription(f.getDescription());
        r.setInstitutId(f.getInstitut().getId());
        r.setInstitutNom(f.getInstitut().getNom());
        r.setNombreNiveaux(f.getNiveaux() != null ? f.getNiveaux().size() : 0);
        r.setCycle(f.getCycle() != null ? f.getCycle().name() : null);
        return r;
    }
}