package bf.igit.memoire_tracker.dto.response;

import bf.igit.memoire_tracker.entity.Memoire;
import lombok.Data;
import java.time.LocalDate;

@Data
public class MemoireResponse {
    private Long id;
    private String titre;
    private String description;
    private String motsCles;
    private String anneeAcademique;
    private String thematique;
    private String resume;
    private LocalDate dateSoumission;
    private Memoire.Statut statut;
    private String urlPdf;

    private Long etudiantId;
    private String etudiantNom;
    private String etudiantPrenom;
    private String matricule;

    private Long encadrantId;
    private String encadrantNom;
    private String encadrantPrenom;

    private String filiereIntitule;
    private String niveauCode;

    public static MemoireResponse from(Memoire m) {
        MemoireResponse r = new MemoireResponse();
        r.setId(m.getId());
        r.setTitre(m.getTitre());
        r.setDescription(m.getDescription());
        r.setMotsCles(m.getMotsCles());
        r.setAnneeAcademique(m.getAnneeAcademique());
        r.setThematique(m.getThematique());
        r.setResume(m.getResume());
        r.setDateSoumission(m.getDateSoumission());
        r.setStatut(m.getStatut());
        r.setUrlPdf(m.getUrlPdf());

        r.setEtudiantId(m.getEtudiant().getId());
        r.setEtudiantNom(m.getEtudiant().getNom());
        r.setEtudiantPrenom(m.getEtudiant().getPrenom());
        r.setMatricule(m.getEtudiant().getMatricule());

        r.setEncadrantId(m.getEncadrant().getId());
        r.setEncadrantNom(m.getEncadrant().getNom());
        r.setEncadrantPrenom(m.getEncadrant().getPrenom());

        // Filière et niveau via inscription active
        if (m.getEtudiant().getInscriptions() != null) {
            m.getEtudiant().getInscriptions().stream()
                    .filter(i -> i.getStatut() ==
                            bf.igit.memoire_tracker.entity.Inscription.Statut.ACTIVE)
                    .findFirst()
                    .ifPresent(i -> {
                        r.setFiliereIntitule(i.getNiveau().getFiliere().getIntitule());
                        r.setNiveauCode(i.getNiveau().getCode());
                    });
        }
        return r;
    }
}