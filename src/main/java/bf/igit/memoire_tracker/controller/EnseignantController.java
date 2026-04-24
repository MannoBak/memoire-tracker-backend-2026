package bf.igit.memoire_tracker.controller;

import bf.igit.memoire_tracker.dto.request.EnseignantRequest;
import bf.igit.memoire_tracker.dto.response.EnseignantResponse;
import bf.igit.memoire_tracker.entity.Enseignant;
import bf.igit.memoire_tracker.entity.User;
import bf.igit.memoire_tracker.exception.ResourceNotFoundException;
import bf.igit.memoire_tracker.repository.EnseignantRepository;
import bf.igit.memoire_tracker.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/enseignants")
@RequiredArgsConstructor
@CrossOrigin(origins = "http://localhost:4200")
public class EnseignantController {

    private final EnseignantRepository enseignantRepository;
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    @GetMapping
    public List<EnseignantResponse> getAll() {
        return enseignantRepository.findAll()
                .stream().map(EnseignantResponse::from).collect(Collectors.toList());
    }

    @GetMapping("/{id}")
    public ResponseEntity<EnseignantResponse> getById(@PathVariable Long id) {
        Enseignant e = enseignantRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Enseignant introuvable : " + id));
        return ResponseEntity.ok(EnseignantResponse.from(e));
    }

    @GetMapping("/search")
    public List<EnseignantResponse> search(@RequestParam String q) {
        return enseignantRepository.search(q)
                .stream().map(EnseignantResponse::from).collect(Collectors.toList());
    }

    @PostMapping
    @PreAuthorize("hasAuthority('ADMINISTRATEUR')")
    public ResponseEntity<EnseignantResponse> create(@RequestBody EnseignantRequest req) {
        if (userRepository.existsByEmail(req.getEmail()))
            throw new RuntimeException("Email déjà utilisé");

        Enseignant e = new Enseignant();
        e.setNom(req.getNom());
        e.setPrenom(req.getPrenom());
        e.setEmail(req.getEmail());
        e.setMotDePasse(passwordEncoder.encode(req.getMotDePasse()));
        e.setRole(User.Role.ENSEIGNANT);
        e.setGrade(req.getGrade());
        e.setSpecialite(req.getSpecialite());

        return ResponseEntity.ok(EnseignantResponse.from(enseignantRepository.save(e)));
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasAuthority('ADMINISTRATEUR')")
    public ResponseEntity<EnseignantResponse> update(
            @PathVariable Long id,
            @RequestBody EnseignantRequest req) {

        Enseignant e = enseignantRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Enseignant introuvable : " + id));

        e.setNom(req.getNom());
        e.setPrenom(req.getPrenom());
        e.setEmail(req.getEmail());
        e.setGrade(req.getGrade());
        e.setSpecialite(req.getSpecialite());

        if (req.getMotDePasse() != null && !req.getMotDePasse().isBlank()) {
            e.setMotDePasse(passwordEncoder.encode(req.getMotDePasse()));
        }

        return ResponseEntity.ok(EnseignantResponse.from(enseignantRepository.save(e)));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasAuthority('ADMINISTRATEUR')")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        enseignantRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}