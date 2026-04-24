package bf.igit.memoire_tracker.service;

import bf.igit.memoire_tracker.dto.request.MemoireRequest;
import bf.igit.memoire_tracker.dto.response.MemoireResponse;
import bf.igit.memoire_tracker.entity.Memoire;
import bf.igit.memoire_tracker.exception.ResourceNotFoundException;
import bf.igit.memoire_tracker.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import java.io.IOException;
import java.nio.file.*;
import java.time.LocalDate;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class MemoireService {

    private final MemoireRepository memoireRepository;
    private final EtudiantRepository etudiantRepository;
    private final EnseignantRepository enseignantRepository;

    private final String uploadDir = "uploads/memoires";

    public List<MemoireResponse> findAll() {
        return memoireRepository.findAll()
                .stream().map(MemoireResponse::from).collect(Collectors.toList());
    }

    public List<MemoireResponse> findByStatut(Memoire.Statut statut) {
        return memoireRepository.findByStatut(statut)
                .stream().map(MemoireResponse::from).collect(Collectors.toList());
    }

    public List<MemoireResponse> findByEtudiant(Long etudiantId) {
        return memoireRepository.findByEtudiantId(etudiantId)
                .stream().map(MemoireResponse::from).collect(Collectors.toList());
    }

    public List<MemoireResponse> findByEncadrant(Long encadrantId) {
        return memoireRepository.findByEncadrantId(encadrantId)
                .stream().map(MemoireResponse::from).collect(Collectors.toList());
    }

    public MemoireResponse findById(Long id) {
        return MemoireResponse.from(getOrThrow(id));
    }

    public List<MemoireResponse> rechercher(String titre, String annee,
                                            String thematique, String motsCles,
                                            Long encadrantId) {
        return memoireRepository.rechercher(titre, annee, thematique, motsCles, encadrantId)
                .stream().map(MemoireResponse::from).collect(Collectors.toList());
    }

    public MemoireResponse create(MemoireRequest req) {
        Memoire m = new Memoire();
        m.setTitre(req.getTitre());
        m.setDescription(req.getDescription());
        m.setMotsCles(req.getMotsCles());
        m.setAnneeAcademique(req.getAnneeAcademique());
        m.setThematique(req.getThematique());
        m.setResume(req.getResume());
        m.setDateSoumission(LocalDate.now());
        m.setStatut(Memoire.Statut.SOUMIS);
        m.setEtudiant(etudiantRepository.findById(req.getEtudiantId())
                .orElseThrow(() -> new ResourceNotFoundException("Étudiant introuvable")));
        m.setEncadrant(enseignantRepository.findById(req.getEncadrantId())
                .orElseThrow(() -> new ResourceNotFoundException("Encadrant introuvable")));
        return MemoireResponse.from(memoireRepository.save(m));
    }

    public MemoireResponse uploadPdf(Long id, MultipartFile file) throws IOException {
        Memoire m = getOrThrow(id);

        String filename = UUID.randomUUID() + "_" + file.getOriginalFilename();
        Path path = Paths.get(uploadDir);
        Files.createDirectories(path);
        Files.copy(file.getInputStream(), path.resolve(filename),
                StandardCopyOption.REPLACE_EXISTING);

        m.setUrlPdf(uploadDir + "/" + filename);
        return MemoireResponse.from(memoireRepository.save(m));
    }

    public MemoireResponse changerStatut(Long id, Memoire.Statut statut) {
        Memoire m = getOrThrow(id);
        m.setStatut(statut);
        return MemoireResponse.from(memoireRepository.save(m));
    }

    public MemoireResponse update(Long id, MemoireRequest req) {
        Memoire m = getOrThrow(id);
        if (m.getStatut() == Memoire.Statut.VALIDE)
            throw new RuntimeException("Un mémoire validé ne peut plus être modifié");

        m.setTitre(req.getTitre());
        m.setDescription(req.getDescription());
        m.setMotsCles(req.getMotsCles());
        m.setThematique(req.getThematique());
        m.setResume(req.getResume());
        return MemoireResponse.from(memoireRepository.save(m));
    }

    public void delete(Long id) {
        memoireRepository.deleteById(id);
    }

    public Memoire getOrThrow(Long id) {
        return memoireRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Mémoire introuvable : " + id));
    }
}