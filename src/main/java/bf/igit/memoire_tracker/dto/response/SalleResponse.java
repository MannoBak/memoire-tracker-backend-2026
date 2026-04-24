package bf.igit.memoire_tracker.dto.response;

import bf.igit.memoire_tracker.entity.Salle;
import lombok.Data;

@Data
public class SalleResponse {
    private Long id;
    private String nom;
    private Integer capacite;
    private String localisation;
    private Boolean disponible;

    public static SalleResponse from(Salle s) {
        SalleResponse r = new SalleResponse();
        r.setId(s.getId());
        r.setNom(s.getNom());
        r.setCapacite(s.getCapacite());
        r.setLocalisation(s.getLocalisation());
        r.setDisponible(s.getDisponible());
        return r;
    }
}