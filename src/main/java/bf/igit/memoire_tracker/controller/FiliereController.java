package bf.igit.memoire_tracker.controller;

import bf.igit.memoire_tracker.dto.request.FiliereRequest;
import bf.igit.memoire_tracker.dto.response.FiliereResponse;
import bf.igit.memoire_tracker.service.FiliereService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/filieres")
@RequiredArgsConstructor
@CrossOrigin(origins = "http://localhost:4200")
public class FiliereController {

    private final FiliereService filiereService;

    @GetMapping
    public List<FiliereResponse> getAll() { return filiereService.findAll(); }

    @GetMapping("/institut/{institutId}")
    public List<FiliereResponse> getByInstitut(@PathVariable Long institutId) {
        return filiereService.findByInstitut(institutId);
    }

    @GetMapping("/{id}")
    public ResponseEntity<FiliereResponse> getById(@PathVariable Long id) {
        return ResponseEntity.ok(filiereService.findById(id));
    }

    @PostMapping
    @PreAuthorize("hasAuthority('ADMINISTRATEUR')")
    public ResponseEntity<FiliereResponse> create(@Valid @RequestBody FiliereRequest req) {
        return ResponseEntity.ok(filiereService.create(req));
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasAuthority('ADMINISTRATEUR')")
    public ResponseEntity<FiliereResponse> update(@PathVariable Long id,
                                                  @Valid @RequestBody FiliereRequest req) {
        return ResponseEntity.ok(filiereService.update(id, req));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasAuthority('ADMINISTRATEUR')")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        filiereService.delete(id);
        return ResponseEntity.noContent().build();
    }
}