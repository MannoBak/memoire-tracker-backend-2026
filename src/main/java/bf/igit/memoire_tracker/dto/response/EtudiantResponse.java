package bf.igit.memoire_tracker.dto.response;

import bf.igit.memoire_tracker.entity.Etudiant;
import lombok.Data;

@Data
public class EtudiantResponse {
    private Long id;
    private String nom;
    private String prenom;
    private String email;
    private String matricule;

    // Infos inscription active
    private String niveauCode;
    private String niveauIntitule;
    private String filiereIntitule;
    private String institutNom;
    private String anneeAcademique;

    public static EtudiantResponse from(Etudiant e) {
        EtudiantResponse r = new EtudiantResponse();
        r.setId(e.getId());
        r.setNom(e.getNom());
        r.setPrenom(e.getPrenom());
        r.setEmail(e.getEmail());
        r.setMatricule(e.getMatricule());

        // Récupérer l'inscription active si elle existe
        if (e.getInscriptions() != null) {
            e.getInscriptions().stream()
                    .filter(i -> i.getStatut() ==
                            bf.igit.memoire_tracker.entity.Inscription.Statut.ACTIVE)
                    .findFirst()
                    .ifPresent(i -> {
                        r.setAnneeAcademique(i.getAnneeAcademique());
                        r.setNiveauCode(i.getNiveau().getCode());
                        r.setNiveauIntitule(i.getNiveau().getIntitule());
                        r.setFiliereIntitule(i.getNiveau().getFiliere().getIntitule());
                        r.setInstitutNom(i.getNiveau().getFiliere().getInstitut().getNom());
                    });
        }
        return r;
    }
}