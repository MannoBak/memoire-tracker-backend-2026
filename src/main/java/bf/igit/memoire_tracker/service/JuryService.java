package bf.igit.memoire_tracker.service;


import bf.igit.memoire_tracker.dto.request.JuryRequest;
import bf.igit.memoire_tracker.dto.response.JuryResponse;
import bf.igit.memoire_tracker.entity.Jury;
import bf.igit.memoire_tracker.entity.Soutenance;
import bf.igit.memoire_tracker.exception.ResourceNotFoundException;
import bf.igit.memoire_tracker.repository.EnseignantRepository;
import bf.igit.memoire_tracker.repository.JuryRepository;
import bf.igit.memoire_tracker.repository.SoutenanceRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class JuryService {

    private final JuryRepository juryRepository;
    private final EnseignantRepository enseignantRepository;
    private final SoutenanceRepository soutenanceRepository;

    // Lister tous les jurys d'une soutenance
    public List<JuryResponse> findBySoutenance(Long soutenanceId) {
        Soutenance soutenance = soutenanceRepository.findById(soutenanceId)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Soutenance introuvable : " + soutenanceId));
        return soutenance.getMembres()
                .stream().map(JuryResponse::from).collect(Collectors.toList());
    }

    // Ajouter un jury à une soutenance
    public JuryResponse ajouterJury(JuryRequest req) {

        // Vérifier que l'enseignant n'est pas déjà dans le jury
        if (juryRepository.existsInSoutenance(req.getEnseignantId(), req.getSoutenanceId())) {
            throw new RuntimeException(
                    "Cet enseignant est déjà membre du jury de cette soutenance"
            );
        }

        // Vérifier qu'un seul PRESIDENT par soutenance
        if ("PRESIDENT".equalsIgnoreCase(req.getRoleJury())) {
            boolean presidentExiste = juryRepository
                    .findBySoutenancesId(req.getSoutenanceId())
                    .stream()
                    .anyMatch(j -> "PRESIDENT".equalsIgnoreCase(j.getRoleJury()));
            if (presidentExiste) {
                throw new RuntimeException(
                        "Cette soutenance a déjà un président de jury"
                );
            }
        }

        Jury jury = new Jury();
        jury.setRoleJury(req.getRoleJury().toUpperCase());
        jury.setEnseignant(
                enseignantRepository.findById(req.getEnseignantId())
                        .orElseThrow(() -> new ResourceNotFoundException("Enseignant introuvable"))
        );

        Jury saved = juryRepository.save(jury);

        // Lier à la soutenance
        Soutenance soutenance = soutenanceRepository.findById(req.getSoutenanceId())
                .orElseThrow(() -> new ResourceNotFoundException("Soutenance introuvable"));
        soutenance.getMembres().add(saved);
        soutenanceRepository.save(soutenance);

        return JuryResponse.from(saved);
    }

    // Retirer un jury d'une soutenance
    public void retirerJury(Long juryId, Long soutenanceId) {
        Soutenance soutenance = soutenanceRepository.findById(soutenanceId)
                .orElseThrow(() -> new ResourceNotFoundException("Soutenance introuvable"));

        soutenance.getMembres().removeIf(j -> j.getId().equals(juryId));
        soutenanceRepository.save(soutenance);
        juryRepository.deleteById(juryId);
    }

    public List<JuryResponse> findAll() {
        return juryRepository.findAll()
                .stream().map(JuryResponse::from).collect(Collectors.toList());
    }
}