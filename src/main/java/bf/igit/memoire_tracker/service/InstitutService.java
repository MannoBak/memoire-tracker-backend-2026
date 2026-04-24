package bf.igit.memoire_tracker.service;

import bf.igit.memoire_tracker.dto.request.InstitutRequest;
import bf.igit.memoire_tracker.dto.response.InstitutResponse;
import bf.igit.memoire_tracker.entity.Institut;
import bf.igit.memoire_tracker.exception.ResourceNotFoundException;
import bf.igit.memoire_tracker.repository.InstitutRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class InstitutService {

    private final InstitutRepository institutRepository;

    public List<InstitutResponse> findAll() {
        return institutRepository.findAll()
                .stream().map(InstitutResponse::from).collect(Collectors.toList());
    }

    public InstitutResponse findById(Long id) {
        return InstitutResponse.from(getOrThrow(id));
    }

    public InstitutResponse create(InstitutRequest req) {
        if (institutRepository.existsByCode(req.getCode()))
            throw new RuntimeException("Code institut déjà utilisé : " + req.getCode());

        Institut i = new Institut();
        i.setCode(req.getCode());
        i.setNom(req.getNom());
        i.setDescription(req.getDescription());
        i.setAdresse(req.getAdresse());
        i.setTelephone(req.getTelephone());
        i.setEmail(req.getEmail());
        return InstitutResponse.from(institutRepository.save(i));
    }

    public InstitutResponse update(Long id, InstitutRequest req) {
        Institut i = getOrThrow(id);
        i.setCode(req.getCode());
        i.setNom(req.getNom());
        i.setDescription(req.getDescription());
        i.setAdresse(req.getAdresse());
        i.setTelephone(req.getTelephone());
        i.setEmail(req.getEmail());
        return InstitutResponse.from(institutRepository.save(i));
    }

    public void delete(Long id) {
        institutRepository.deleteById(id);
    }

    public Institut getOrThrow(Long id) {
        return institutRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Institut introuvable : " + id));
    }
}