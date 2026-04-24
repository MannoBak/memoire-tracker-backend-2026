package bf.igit.memoire_tracker.service;

import bf.igit.memoire_tracker.dto.request.SalleRequest;
import bf.igit.memoire_tracker.dto.response.SalleResponse;
import bf.igit.memoire_tracker.entity.Salle;
import bf.igit.memoire_tracker.exception.ResourceNotFoundException;
import bf.igit.memoire_tracker.repository.SalleRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class SalleService {

    private final SalleRepository salleRepository;

    public List<SalleResponse> findAll() {
        return salleRepository.findAll()
                .stream().map(SalleResponse::from).collect(Collectors.toList());
    }

    public List<SalleResponse> findDisponibles() {
        return salleRepository.findByDisponibleTrue()
                .stream().map(SalleResponse::from).collect(Collectors.toList());
    }

    public List<SalleResponse> findDisponiblesAt(LocalDateTime dateHeure) {
        return salleRepository.findDisponiblesAt(dateHeure)
                .stream().map(SalleResponse::from).collect(Collectors.toList());
    }

    public SalleResponse findById(Long id) {
        return SalleResponse.from(getOrThrow(id));
    }

    public SalleResponse create(SalleRequest req) {
        if (salleRepository.existsByNom(req.getNom()))
            throw new RuntimeException("Une salle avec ce nom existe déjà");

        Salle s = new Salle();
        s.setNom(req.getNom());
        s.setCapacite(req.getCapacite());
        s.setLocalisation(req.getLocalisation());
        s.setDisponible(req.getDisponible() != null ? req.getDisponible() : true);
        return SalleResponse.from(salleRepository.save(s));
    }

    public SalleResponse update(Long id, SalleRequest req) {
        Salle s = getOrThrow(id);
        s.setNom(req.getNom());
        s.setCapacite(req.getCapacite());
        s.setLocalisation(req.getLocalisation());
        s.setDisponible(req.getDisponible());
        return SalleResponse.from(salleRepository.save(s));
    }

    public void delete(Long id) {
        salleRepository.deleteById(id);
    }

    public Salle getOrThrow(Long id) {
        return salleRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Salle introuvable : " + id));
    }
}