package bf.igit.memoire_tracker.service;

import bf.igit.memoire_tracker.dto.request.SoutenanceRequest;
import bf.igit.memoire_tracker.dto.response.SoutenanceResponse;
import bf.igit.memoire_tracker.entity.Soutenance;
import bf.igit.memoire_tracker.exception.ResourceNotFoundException;
import bf.igit.memoire_tracker.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class SoutenanceService {

    private final SoutenanceRepository soutenanceRepository;
    private final MemoireRepository memoireRepository;
    private final SalleRepository salleRepository;
    private final JuryRepository juryRepository;

    public List<SoutenanceResponse> findAll() {
        return soutenanceRepository.findAll()
                .stream().map(SoutenanceResponse::from).collect(Collectors.toList());
    }

    public SoutenanceResponse findById(Long id) {
        return SoutenanceResponse.from(getOrThrow(id));
    }

    public SoutenanceResponse create(SoutenanceRequest req) {

        // Vérifier qu'une soutenance n'existe pas déjà pour ce mémoire
        boolean existe = soutenanceRepository.findAll().stream()
                .anyMatch(s -> s.getMemoire() != null &&
                        s.getMemoire().getId().equals(req.getMemoireId()));
        if (existe) {
            throw new RuntimeException(
                    "Une soutenance existe déjà pour ce mémoire. " +
                            "Veuillez modifier la soutenance existante."
            );
        }

        // Vérifier conflit de salle au même créneau
        if (soutenanceRepository.existsConflitSalle(
                req.getSalleId(), req.getDateHeure(), -1L)) {
            throw new RuntimeException(
                    "Cette salle est déjà occupée à ce créneau."
            );
        }

        Soutenance s = new Soutenance();
        s.setDateHeure(req.getDateHeure());
        s.setNoteFinale(req.getNoteFinale());
        s.setSalle(salleRepository.findById(req.getSalleId())
                .orElseThrow(() -> new ResourceNotFoundException("Salle introuvable")));
        s.setMemoire(memoireRepository.findById(req.getMemoireId())
                .orElseThrow(() -> new ResourceNotFoundException("Mémoire introuvable")));

        if (req.getJuryIds() != null && !req.getJuryIds().isEmpty()) {
            s.setMembres(juryRepository.findAllById(req.getJuryIds()));
        }

        return SoutenanceResponse.from(soutenanceRepository.save(s));
    }

    public SoutenanceResponse update(Long id, SoutenanceRequest req) {
        Soutenance s = getOrThrow(id);

        // Vérifier conflit de salle en excluant la soutenance courante
        if (soutenanceRepository.existsConflitSalle(
                req.getSalleId(), req.getDateHeure(), id)) {
            throw new RuntimeException(
                    "Cette salle est déjà occupée à ce créneau."
            );
        }

        s.setDateHeure(req.getDateHeure());
        s.setNoteFinale(req.getNoteFinale());
        s.setSalle(salleRepository.findById(req.getSalleId())
                .orElseThrow(() -> new ResourceNotFoundException("Salle introuvable")));

        if (req.getJuryIds() != null) {
            s.setMembres(juryRepository.findAllById(req.getJuryIds()));
        }

        return SoutenanceResponse.from(soutenanceRepository.save(s));
    }

    public void delete(Long id) {
        soutenanceRepository.deleteById(id);
    }

    public Soutenance getOrThrow(Long id) {
        return soutenanceRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Soutenance introuvable : " + id));
    }
}