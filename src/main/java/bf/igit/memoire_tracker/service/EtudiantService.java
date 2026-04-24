package bf.igit.memoire_tracker.service;

import bf.igit.memoire_tracker.dto.request.EtudiantRequest;
import bf.igit.memoire_tracker.dto.response.EtudiantResponse;
import bf.igit.memoire_tracker.entity.Etudiant;
import bf.igit.memoire_tracker.entity.Inscription;
import bf.igit.memoire_tracker.repository.EtudiantRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class EtudiantService {

    private final EtudiantRepository etudiantRepository;
    private final PasswordEncoder passwordEncoder;

    public List<EtudiantResponse> getAll() {
        return etudiantRepository.findAll()
                .stream()
                .map(this::toResponse)
                .toList();
    }

    public EtudiantResponse getById(Long id) {
        Etudiant e = etudiantRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Étudiant non trouvé : " + id));
        return toResponse(e);
    }

    public List<EtudiantResponse> search(String q) {
        return etudiantRepository.search(q)  // ← utilise la méthode existante
                .stream()
                .map(this::toResponse)
                .toList();
    }

    public EtudiantResponse update(Long id, EtudiantRequest req) {
        Etudiant e = etudiantRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Étudiant non trouvé : " + id));

        e.setNom(req.getNom());
        e.setPrenom(req.getPrenom());
        e.setEmail(req.getEmail());
        e.setMatricule(req.getMatricule());

        if (req.getMotDePasse() != null && !req.getMotDePasse().isBlank()) {
            e.setMotDePasse(passwordEncoder.encode(req.getMotDePasse()));
        }

        return toResponse(etudiantRepository.save(e));
    }

    public void delete(Long id) {
        if (!etudiantRepository.existsById(id))
            throw new RuntimeException("Étudiant non trouvé : " + id);
        etudiantRepository.deleteById(id);
    }

    private EtudiantResponse toResponse(Etudiant e) {
        // Récupérer l'inscription active si elle existe
        Inscription inscription = e.getInscriptions() == null ? null :
                e.getInscriptions().stream()
                        .filter(i -> "ACTIVE".equals(i.getStatut().name()))
                        .findFirst()
                        .orElse(
                                e.getInscriptions().stream()
                                        .findFirst()
                                        .orElse(null)
                        );

        EtudiantResponse r = new EtudiantResponse();
        r.setId(e.getId());
        r.setNom(e.getNom());
        r.setPrenom(e.getPrenom());
        r.setEmail(e.getEmail());
        r.setMatricule(e.getMatricule());

        if (inscription != null && inscription.getNiveau() != null) {
            r.setNiveauCode(inscription.getNiveau().getCode());
            r.setNiveauIntitule(inscription.getNiveau().getIntitule());
            r.setAnneeAcademique(inscription.getAnneeAcademique());

            if (inscription.getNiveau().getFiliere() != null) {
                r.setFiliereIntitule(inscription.getNiveau().getFiliere().getIntitule());

                if (inscription.getNiveau().getFiliere().getInstitut() != null) {
                    r.setInstitutNom(inscription.getNiveau().getFiliere().getInstitut().getNom());
                }
            }
        }

        return r;
    }
}