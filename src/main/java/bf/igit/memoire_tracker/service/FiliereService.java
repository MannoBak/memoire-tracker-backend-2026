package bf.igit.memoire_tracker.service;

import bf.igit.memoire_tracker.dto.request.FiliereRequest;
import bf.igit.memoire_tracker.dto.response.FiliereResponse;
import bf.igit.memoire_tracker.entity.Filiere;
import bf.igit.memoire_tracker.entity.Niveau;
import bf.igit.memoire_tracker.exception.ResourceNotFoundException;
import bf.igit.memoire_tracker.repository.FiliereRepository;
import bf.igit.memoire_tracker.repository.NiveauRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class FiliereService {

    private final FiliereRepository filiereRepository;
    private final InstitutService institutService;
    private final NiveauRepository niveauRepository;

    public List<FiliereResponse> findAll() {
        return filiereRepository.findAll()
                .stream().map(FiliereResponse::from).collect(Collectors.toList());
    }

    public List<FiliereResponse> findByInstitut(Long institutId) {
        return filiereRepository.findByInstitutIdOrderByIntituleAsc(institutId)
                .stream().map(FiliereResponse::from).collect(Collectors.toList());
    }

    public FiliereResponse findById(Long id) {
        return FiliereResponse.from(getOrThrow(id));
    }

//    public FiliereResponse create(FiliereRequest req) {
//        if (filiereRepository.existsByCode(req.getCode()))
//            throw new RuntimeException("Code filière déjà utilisé : " + req.getCode());
//
//        Filiere f = new Filiere();
//        f.setCode(req.getCode());
//        f.setIntitule(req.getIntitule());
//        f.setDescription(req.getDescription());
//        f.setInstitut(institutService.getOrThrow(req.getInstitutId()));
//        return FiliereResponse.from(filiereRepository.save(f));
//    }


    public FiliereResponse update(Long id, FiliereRequest req) {
        Filiere f = getOrThrow(id);
        f.setCode(req.getCode());
        f.setIntitule(req.getIntitule());
        f.setDescription(req.getDescription());
        if (req.getInstitutId() != null)
            f.setInstitut(institutService.getOrThrow(req.getInstitutId()));
        return FiliereResponse.from(filiereRepository.save(f));
    }

    public void delete(Long id) {
        filiereRepository.deleteById(id);
    }

    public Filiere getOrThrow(Long id) {
        return filiereRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Filière introuvable : " + id));
    }

    public FiliereResponse create(FiliereRequest req) {
        if (filiereRepository.existsByCode(req.getCode()))
            throw new RuntimeException("Code filière déjà utilisé : " + req.getCode());

        Filiere f = new Filiere();
        f.setCode(req.getCode());
        f.setIntitule(req.getIntitule());
        f.setDescription(req.getDescription());
        f.setCycle(req.getCycle());
        f.setInstitut(institutService.getOrThrow(req.getInstitutId()));
        Filiere saved = filiereRepository.save(f);

        // Générer les niveaux automatiquement selon le cycle
        genererNiveaux(saved);

        return FiliereResponse.from(filiereRepository.findById(saved.getId()).orElse(saved));
    }

    private void genererNiveaux(Filiere filiere) {
        List<String[]> niveauxParCycle = switch (filiere.getCycle()) {
            case LICENCE  -> List.of(
                    new String[]{"L1", "Licence 1"},
                    new String[]{"L2", "Licence 2"},
                    new String[]{"L3", "Licence 3"}
            );
            case MASTER   -> List.of(
                    new String[]{"M1", "Master 1"},
                    new String[]{"M2", "Master 2"}
            );
            case INGENIEUR -> List.of(
                    new String[]{"I1", "Ingéniorat 1"},
                    new String[]{"I2", "Ingéniorat 2"},
                    new String[]{"I3", "Ingéniorat 3"}
            );
            case DOCTORAT -> List.of(
                    new String[]{"D1", "Doctorat 1"},
                    new String[]{"D2", "Doctorat 2"},
                    new String[]{"D3", "Doctorat 3"}
            );
        };

        for (int i = 0; i < niveauxParCycle.size(); i++) {
            Niveau n = new Niveau();
            n.setCode(niveauxParCycle.get(i)[0]);
            n.setIntitule(niveauxParCycle.get(i)[1]);
            n.setOrdre(i + 1);
            n.setFiliere(filiere);
            niveauRepository.save(n);
        }
    }
}