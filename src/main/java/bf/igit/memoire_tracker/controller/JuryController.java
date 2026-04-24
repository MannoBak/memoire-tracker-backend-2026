package bf.igit.memoire_tracker.controller;


import bf.igit.memoire_tracker.dto.request.JuryRequest;
import bf.igit.memoire_tracker.dto.response.JuryResponse;
import bf.igit.memoire_tracker.service.JuryService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/jurys")
@RequiredArgsConstructor
@CrossOrigin(origins = "http://localhost:4200")
public class JuryController {

    private final JuryService juryService;

    @GetMapping
    public List<JuryResponse> getAll() {
        return juryService.findAll();
    }

    @GetMapping("/soutenance/{soutenanceId}")
    public List<JuryResponse> getBySoutenance(@PathVariable Long soutenanceId) {
        return juryService.findBySoutenance(soutenanceId);
    }

    @PostMapping
    @PreAuthorize("hasAuthority('ADMINISTRATEUR')")
    public ResponseEntity<JuryResponse> ajouter(@Valid @RequestBody JuryRequest req) {
        return ResponseEntity.ok(juryService.ajouterJury(req));
    }

    @DeleteMapping("/{juryId}/soutenance/{soutenanceId}")
    @PreAuthorize("hasAuthority('ADMINISTRATEUR')")
    public ResponseEntity<Void> retirer(
            @PathVariable Long juryId,
            @PathVariable Long soutenanceId) {
        juryService.retirerJury(juryId, soutenanceId);
        return ResponseEntity.noContent().build();
    }
}