package bf.igit.memoire_tracker.controller;

import bf.igit.memoire_tracker.dto.request.NiveauRequest;
import bf.igit.memoire_tracker.dto.response.NiveauResponse;
import bf.igit.memoire_tracker.service.NiveauService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/niveaux")
@RequiredArgsConstructor
@CrossOrigin(origins = "http://localhost:4200")
public class NiveauController {

    private final NiveauService niveauService;

    @GetMapping
    public List<NiveauResponse> getAll() { return niveauService.findAll(); }

    @GetMapping("/filiere/{filiereId}")
    public List<NiveauResponse> getByFiliere(@PathVariable Long filiereId) {
        return niveauService.findByFiliere(filiereId);
    }

    @GetMapping("/{id}")
    public ResponseEntity<NiveauResponse> getById(@PathVariable Long id) {
        return ResponseEntity.ok(niveauService.findById(id));
    }

    @PostMapping
    @PreAuthorize("hasAuthority('ADMINISTRATEUR')")
    public ResponseEntity<NiveauResponse> create(@Valid @RequestBody NiveauRequest req) {
        return ResponseEntity.ok(niveauService.create(req));
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasAuthority('ADMINISTRATEUR')")
    public ResponseEntity<NiveauResponse> update(@PathVariable Long id,
                                                 @Valid @RequestBody NiveauRequest req) {
        return ResponseEntity.ok(niveauService.update(id, req));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasAuthority('ADMINISTRATEUR')")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        niveauService.delete(id);
        return ResponseEntity.noContent().build();
    }
}