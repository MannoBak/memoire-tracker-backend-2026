package bf.igit.memoire_tracker.dto.response;

import bf.igit.memoire_tracker.entity.Institut;
import lombok.Data;
import java.util.List;

@Data
public class InstitutResponse {
    private Long id;
    private String code;
    private String nom;
    private String description;
    private String adresse;
    private String telephone;
    private String email;
    private int nombreFilieres;

    public static InstitutResponse from(Institut i) {
        InstitutResponse r = new InstitutResponse();
        r.setId(i.getId());
        r.setCode(i.getCode());
        r.setNom(i.getNom());
        r.setDescription(i.getDescription());
        r.setAdresse(i.getAdresse());
        r.setTelephone(i.getTelephone());
        r.setEmail(i.getEmail());
        r.setNombreFilieres(i.getFilieres() != null ? i.getFilieres().size() : 0);
        return r;
    }
}
