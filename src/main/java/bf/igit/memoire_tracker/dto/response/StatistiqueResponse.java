package bf.igit.memoire_tracker.dto.response;

import lombok.AllArgsConstructor;
import lombok.Data;
import java.util.List;
import java.util.Map;

@Data
@AllArgsConstructor
public class StatistiqueResponse {
    private long totalMemoires;
    private long totalEtudiants;
    private long totalEnseignants;
    private long totalSoutenances;
    private Double moyenneGenerale;
    private Map<String, Long> memoiresParAnnee;
    private Map<String, Long> memoiresParFiliere;
    private Map<String, Long> inscriptionsParAnnee;
    private Map<String, Double> moyenneParFiliere;
    private List<TopEncadrantDTO> topEncadrants;

    @Data
    @AllArgsConstructor
    public static class TopEncadrantDTO {
        private String nom;
        private String prenom;
        private String specialite;
        private Long totalMemoires;
    }
}