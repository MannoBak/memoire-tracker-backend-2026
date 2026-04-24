package bf.igit.memoire_tracker.controller;

import bf.igit.memoire_tracker.dto.request.EtudiantRequest;
import bf.igit.memoire_tracker.dto.response.EtudiantResponse;
import bf.igit.memoire_tracker.entity.Etudiant;
import bf.igit.memoire_tracker.exception.ResourceNotFoundException;
import bf.igit.memoire_tracker.repository.EtudiantRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/etudiants")
@RequiredArgsConstructor
@CrossOrigin(origins = "http://localhost:4200")
public class EtudiantController {

    private final EtudiantRepository etudiantRepository;
    private final PasswordEncoder passwordEncoder;

    @GetMapping
    public List<EtudiantResponse> getAll() {
        return etudiantRepository.findAll()
                .stream().map(EtudiantResponse::from).collect(Collectors.toList());
    }

    @GetMapping("/{id}")
    public ResponseEntity<EtudiantResponse> getById(@PathVariable Long id) {
        Etudiant e = etudiantRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Étudiant introuvable : " + id));
        return ResponseEntity.ok(EtudiantResponse.from(e));
    }

    @GetMapping("/search")
    public List<EtudiantResponse> search(@RequestParam String q) {
        return etudiantRepository.search(q)
                .stream().map(EtudiantResponse::from).collect(Collectors.toList());
    }

    @PutMapping("/{id}")
    public ResponseEntity<EtudiantResponse> update(
            @PathVariable Long id,
            @RequestBody EtudiantRequest req) {

        Etudiant e = etudiantRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Étudiant introuvable : " + id));

        e.setNom(req.getNom());
        e.setPrenom(req.getPrenom());
        e.setEmail(req.getEmail());
        e.setMatricule(req.getMatricule());

        if (req.getMotDePasse() != null && !req.getMotDePasse().isBlank()) {
            e.setMotDePasse(passwordEncoder.encode(req.getMotDePasse()));
        }

        return ResponseEntity.ok(EtudiantResponse.from(etudiantRepository.save(e)));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        if (!etudiantRepository.existsById(id))
            throw new ResourceNotFoundException("Étudiant introuvable : " + id);
        etudiantRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}