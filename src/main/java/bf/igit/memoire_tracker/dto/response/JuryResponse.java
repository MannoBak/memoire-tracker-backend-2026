package bf.igit.memoire_tracker.dto.response;


import bf.igit.memoire_tracker.entity.Jury;
import lombok.Data;

@Data
public class JuryResponse {
    private Long id;
    private String roleJury;
    private Long enseignantId;
    private String enseignantNom;
    private String enseignantPrenom;
    private String enseignantGrade;
    private Long soutenanceId;

    public static JuryResponse from(Jury j) {
        JuryResponse r = new JuryResponse();
        r.setId(j.getId());
        r.setRoleJury(j.getRoleJury());
        if (j.getEnseignant() != null) {
            r.setEnseignantId(j.getEnseignant().getId());
            r.setEnseignantNom(j.getEnseignant().getNom());
            r.setEnseignantPrenom(j.getEnseignant().getPrenom());
            r.setEnseignantGrade(j.getEnseignant().getGrade());
        }
        return r;
    }
}