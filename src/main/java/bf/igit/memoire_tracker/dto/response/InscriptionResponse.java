package bf.igit.memoire_tracker.dto.response;

import bf.igit.memoire_tracker.entity.Inscription;
import lombok.Data;
import java.time.LocalDate;

@Data
public class InscriptionResponse {
    private Long id;
    private String anneeAcademique;
    private LocalDate dateInscription;
    private Inscription.Statut statut;

    private Long etudiantId;
    private String etudiantNom;
    private String etudiantPrenom;
    private String matricule;

    private Long niveauId;
    private String niveauCode;
    private String niveauIntitule;
    private String filiereIntitule;
    private String institutNom;

    public static InscriptionResponse from(Inscription i) {
        InscriptionResponse r = new InscriptionResponse();
        r.setId(i.getId());
        r.setAnneeAcademique(i.getAnneeAcademique());
        r.setDateInscription(i.getDateInscription());
        r.setStatut(i.getStatut());

        r.setEtudiantId(i.getEtudiant().getId());
        r.setEtudiantNom(i.getEtudiant().getNom());
        r.setEtudiantPrenom(i.getEtudiant().getPrenom());
        r.setMatricule(i.getEtudiant().getMatricule());

        r.setNiveauId(i.getNiveau().getId());
        r.setNiveauCode(i.getNiveau().getCode());
        r.setNiveauIntitule(i.getNiveau().getIntitule());
        r.setFiliereIntitule(i.getNiveau().getFiliere().getIntitule());
        r.setInstitutNom(i.getNiveau().getFiliere().getInstitut().getNom());

        return r;
    }
}