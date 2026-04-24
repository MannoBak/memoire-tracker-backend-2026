package bf.igit.memoire_tracker.controller;

import bf.igit.memoire_tracker.dto.request.InstitutRequest;
import bf.igit.memoire_tracker.dto.response.InstitutResponse;
import bf.igit.memoire_tracker.service.InstitutService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/instituts")
@RequiredArgsConstructor
@CrossOrigin(origins = "http://localhost:4200")
public class InstitutController {

    private final InstitutService institutService;

    @GetMapping
    public List<InstitutResponse> getAll() { return institutService.findAll(); }

    @GetMapping("/{id}")
    public ResponseEntity<InstitutResponse> getById(@PathVariable Long id) {
        return ResponseEntity.ok(institutService.findById(id));
    }

    @PostMapping
    @PreAuthorize("hasAuthority('ADMINISTRATEUR')")
    public ResponseEntity<InstitutResponse> create(@Valid @RequestBody InstitutRequest req) {
        return ResponseEntity.ok(institutService.create(req));
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasAuthority('ADMINISTRATEUR')")
    public ResponseEntity<InstitutResponse> update(@PathVariable Long id,
                                                   @Valid @RequestBody InstitutRequest req) {
        return ResponseEntity.ok(institutService.update(id, req));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasAuthority('ADMINISTRATEUR')")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        institutService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
