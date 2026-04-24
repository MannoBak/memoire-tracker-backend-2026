package bf.igit.memoire_tracker.service;

import bf.igit.memoire_tracker.dto.request.NiveauRequest;
import bf.igit.memoire_tracker.dto.response.NiveauResponse;
import bf.igit.memoire_tracker.entity.Niveau;
import bf.igit.memoire_tracker.exception.ResourceNotFoundException;
import bf.igit.memoire_tracker.repository.NiveauRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class NiveauService {

    private final NiveauRepository niveauRepository;
    private final FiliereService filiereService;

    public List<NiveauResponse> findAll() {
        return niveauRepository.findAll()
                .stream().map(NiveauResponse::from).collect(Collectors.toList());
    }

    public List<NiveauResponse> findByFiliere(Long filiereId) {
        return niveauRepository.findByFiliereIdOrderByOrdreAsc(filiereId)
                .stream().map(NiveauResponse::from).collect(Collectors.toList());
    }

    public NiveauResponse findById(Long id) {
        return NiveauResponse.from(getOrThrow(id));
    }

    public NiveauResponse create(NiveauRequest req) {
        if (niveauRepository.existsByCodeAndFiliereId(req.getCode(), req.getFiliereId()))
            throw new RuntimeException("Ce niveau existe déjà dans cette filière");

        Niveau n = new Niveau();
        n.setCode(req.getCode());
        n.setIntitule(req.getIntitule());
        n.setOrdre(req.getOrdre());
        n.setFiliere(filiereService.getOrThrow(req.getFiliereId()));
        return NiveauResponse.from(niveauRepository.save(n));
    }

    public NiveauResponse update(Long id, NiveauRequest req) {
        Niveau n = getOrThrow(id);
        n.setCode(req.getCode());
        n.setIntitule(req.getIntitule());
        n.setOrdre(req.getOrdre());
        return NiveauResponse.from(niveauRepository.save(n));
    }

    public void delete(Long id) {
        niveauRepository.deleteById(id);
    }

    public Niveau getOrThrow(Long id) {
        return niveauRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Niveau introuvable : " + id));
    }
}
