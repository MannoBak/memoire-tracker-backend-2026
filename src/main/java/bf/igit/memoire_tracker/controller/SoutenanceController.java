package bf.igit.memoire_tracker.controller;

import bf.igit.memoire_tracker.dto.request.SoutenanceRequest;
import bf.igit.memoire_tracker.dto.response.SoutenanceResponse;
import bf.igit.memoire_tracker.service.SoutenanceService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/soutenances")
@RequiredArgsConstructor
@CrossOrigin(origins = "http://localhost:4200")
public class SoutenanceController {

    private final SoutenanceService soutenanceService;

    @GetMapping
    public List<SoutenanceResponse> getAll() { return soutenanceService.findAll(); }

    @GetMapping("/{id}")
    public ResponseEntity<SoutenanceResponse> getById(@PathVariable Long id) {
        return ResponseEntity.ok(soutenanceService.findById(id));
    }

    @PostMapping
    @PreAuthorize("hasAuthority('ADMINISTRATEUR')")
    public ResponseEntity<SoutenanceResponse> create(
            @Valid @RequestBody SoutenanceRequest req) {
        return ResponseEntity.ok(soutenanceService.create(req));
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasAuthority('ADMINISTRATEUR')")
    public ResponseEntity<SoutenanceResponse> update(@PathVariable Long id,
                                                     @Valid @RequestBody SoutenanceRequest req) {
        return ResponseEntity.ok(soutenanceService.update(id, req));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasAuthority('ADMINISTRATEUR')")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        soutenanceService.delete(id);
        return ResponseEntity.noContent().build();
    }
}