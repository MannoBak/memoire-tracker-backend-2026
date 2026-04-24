package bf.igit.memoire_tracker.dto.response;

import bf.igit.memoire_tracker.entity.Niveau;
import lombok.Data;

@Data
public class NiveauResponse {
    private Long id;
    private String code;
    private String intitule;
    private Integer ordre;
    private Long filiereId;
    private String filiereIntitule;

    public static NiveauResponse from(Niveau n) {
        NiveauResponse r = new NiveauResponse();
        r.setId(n.getId());
        r.setCode(n.getCode());
        r.setIntitule(n.getIntitule());
        r.setOrdre(n.getOrdre());
        r.setFiliereId(n.getFiliere().getId());
        r.setFiliereIntitule(n.getFiliere().getIntitule());
        return r;
    }
}
