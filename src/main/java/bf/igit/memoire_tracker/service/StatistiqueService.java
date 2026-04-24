package bf.igit.memoire_tracker.service;

import bf.igit.memoire_tracker.dto.response.StatistiqueResponse;
import bf.igit.memoire_tracker.dto.response.StatistiqueResponse.TopEncadrantDTO;
import bf.igit.memoire_tracker.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class StatistiqueService {

    private final MemoireRepository memoireRepository;
    private final EtudiantRepository etudiantRepository;
    private final EnseignantRepository enseignantRepository;
    private final SoutenanceRepository soutenanceRepository;
    private final InscriptionRepository inscriptionRepository;

    public StatistiqueResponse getStats() {

        long totalMemoires    = memoireRepository.count();
        long totalEtudiants   = etudiantRepository.count();
        long totalEnseignants = enseignantRepository.count();
        long totalSoutenances = soutenanceRepository.count();

        Double moyenneGenerale = null;
        try { moyenneGenerale = soutenanceRepository.moyenneGenerale(); }
        catch (Exception ignored) {}

        Map<String, Long> memoiresParAnnee = new LinkedHashMap<>();
        try { memoiresParAnnee = toMap(memoireRepository.countByAnnee()); }
        catch (Exception ignored) {}

        Map<String, Long> memoiresParFiliere = new LinkedHashMap<>();
        try { memoiresParFiliere = toMap(memoireRepository.countByFiliere()); }
        catch (Exception ignored) {}

        Map<String, Long> inscriptionsParAnnee = new LinkedHashMap<>();
        try { inscriptionsParAnnee = toMap(inscriptionRepository.countByAnnee()); }
        catch (Exception ignored) {}

        Map<String, Double> moyenneParFiliere = new LinkedHashMap<>();
        try {
            moyenneParFiliere = memoireRepository.avgNoteByFiliere()
                    .stream().collect(Collectors.toMap(
                            row -> (String) row[0],
                            row -> row[1] != null ? ((Number) row[1]).doubleValue() : 0.0
                    ));
        } catch (Exception ignored) {}

        // Top encadrants — données simples, pas d'entités
        List<TopEncadrantDTO> topEncadrants = new ArrayList<>();
        try {
            topEncadrants = enseignantRepository.topEncadrants()
                    .stream()
                    .map(row -> new TopEncadrantDTO(
                            (String) row[0],
                            (String) row[1],
                            (String) row[2],
                            ((Number) row[3]).longValue()
                    ))
                    .collect(Collectors.toList());
        } catch (Exception ignored) {}

        return new StatistiqueResponse(
                totalMemoires, totalEtudiants, totalEnseignants,
                totalSoutenances, moyenneGenerale,
                memoiresParAnnee, memoiresParFiliere,
                inscriptionsParAnnee, moyenneParFiliere,
                topEncadrants
        );
    }

    private Map<String, Long> toMap(List<Object[]> rows) {
        Map<String, Long> result = new LinkedHashMap<>();
        for (Object[] row : rows) {
            if (row[0] != null)
                result.put(String.valueOf(row[0]), ((Number) row[1]).longValue());
        }
        return result;
    }
}