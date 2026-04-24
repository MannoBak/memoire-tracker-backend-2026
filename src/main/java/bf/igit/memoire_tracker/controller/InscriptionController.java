package bf.igit.memoire_tracker.controller;

import bf.igit.memoire_tracker.dto.request.InscriptionRequest;
import bf.igit.memoire_tracker.dto.response.InscriptionResponse;
import bf.igit.memoire_tracker.service.InscriptionService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/inscriptions")
@RequiredArgsConstructor
@CrossOrigin(origins = "http://localhost:4200")
public class InscriptionController {

    private final InscriptionService inscriptionService;

    @GetMapping
    @PreAuthorize("hasAuthority('ADMINISTRATEUR')")
    public List<InscriptionResponse> getAll() { return inscriptionService.findAll(); }

    @GetMapping("/etudiant/{etudiantId}")
    public List<InscriptionResponse> getByEtudiant(@PathVariable Long etudiantId) {
        return inscriptionService.findByEtudiant(etudiantId);
    }

    @GetMapping("/etudiant/{etudiantId}/active")
    public ResponseEntity<InscriptionResponse> getActive(@PathVariable Long etudiantId) {
        return ResponseEntity.ok(inscriptionService.findActive(etudiantId));
    }

    @PostMapping
    @PreAuthorize("hasAnyAuthority('ADMINISTRATEUR', 'ETUDIANT')")
    public ResponseEntity<InscriptionResponse> inscrire(
            @Valid @RequestBody InscriptionRequest req) {
        return ResponseEntity.ok(inscriptionService.inscrire(req));
    }

    @PatchMapping("/{id}/suspendre")
    @PreAuthorize("hasAuthority('ADMINISTRATEUR')")
    public ResponseEntity<InscriptionResponse> suspendre(@PathVariable Long id) {
        return ResponseEntity.ok(inscriptionService.suspendre(id));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasAuthority('ADMINISTRATEUR')")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        inscriptionService.delete(id);
        return ResponseEntity.noContent().build();
    }

    @PatchMapping("/{id}/annuler")
    @PreAuthorize("hasAuthority('ADMINISTRATEUR')")
    public ResponseEntity<InscriptionResponse> annuler(@PathVariable Long id) {
        return ResponseEntity.ok(inscriptionService.annuler(id));
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasAuthority('ADMINISTRATEUR')")
    public ResponseEntity<InscriptionResponse> modifier(
            @PathVariable Long id,
            @Valid @RequestBody InscriptionRequest req) {
        return ResponseEntity.ok(inscriptionService.modifier(id, req));
    }
}