package bf.igit.memoire_tracker.dto.response;


import bf.igit.memoire_tracker.entity.Soutenance;
import lombok.Data;
import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Data
public class SoutenanceResponse {
    private Long id;
    private LocalDateTime dateHeure;
    private Double noteFinale;

    private Long salleId;
    private String salleNom;

    private Long memoireId;
    private String memoireTitre;
    private String etudiantNom;

    private List<String> membresJury;

    public static SoutenanceResponse from(Soutenance s) {
        SoutenanceResponse r = new SoutenanceResponse();
        r.setId(s.getId());
        r.setDateHeure(s.getDateHeure());
        r.setNoteFinale(s.getNoteFinale());

        if (s.getSalle() != null) {
            r.setSalleId(s.getSalle().getId());
            r.setSalleNom(s.getSalle().getNom());
        }

        if (s.getMemoire() != null) {
            r.setMemoireId(s.getMemoire().getId());
            r.setMemoireTitre(s.getMemoire().getTitre());
            r.setEtudiantNom(
                    s.getMemoire().getEtudiant().getNom() + " " +
                            s.getMemoire().getEtudiant().getPrenom()
            );
        }

        if (s.getMembres() != null) {
            r.setMembresJury(
                    s.getMembres().stream()
                            .map(j -> j.getEnseignant().getNom() + " " +
                                    j.getEnseignant().getPrenom() +
                                    " (" + j.getRoleJury() + ")")
                            .collect(Collectors.toList())
            );
        }
        return r;
    }
}