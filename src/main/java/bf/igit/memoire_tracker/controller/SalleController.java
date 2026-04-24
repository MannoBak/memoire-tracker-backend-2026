package bf.igit.memoire_tracker.controller;

import bf.igit.memoire_tracker.dto.request.SalleRequest;
import bf.igit.memoire_tracker.dto.response.SalleResponse;
import bf.igit.memoire_tracker.service.SalleService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/api/salles")
@RequiredArgsConstructor
@CrossOrigin(origins = "http://localhost:4200")
public class SalleController {

    private final SalleService salleService;

    @GetMapping
    public List<SalleResponse> getAll() { return salleService.findAll(); }

    @GetMapping("/disponibles")
    public List<SalleResponse> getDisponibles() { return salleService.findDisponibles(); }

    @GetMapping("/disponibles-at")
    public List<SalleResponse> getDisponiblesAt(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)
            LocalDateTime dateHeure) {
        return salleService.findDisponiblesAt(dateHeure);
    }

    @GetMapping("/{id}")
    public ResponseEntity<SalleResponse> getById(@PathVariable Long id) {
        return ResponseEntity.ok(salleService.findById(id));
    }

    @PostMapping
    @PreAuthorize("hasAuthority('ADMINISTRATEUR')")
    public ResponseEntity<SalleResponse> create(@Valid @RequestBody SalleRequest req) {
        return ResponseEntity.ok(salleService.create(req));
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasAuthority('ADMINISTRATEUR')")
    public ResponseEntity<SalleResponse> update(@PathVariable Long id,
                                                @Valid @RequestBody SalleRequest req) {
        return ResponseEntity.ok(salleService.update(id, req));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasAuthority('ADMINISTRATEUR')")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        salleService.delete(id);
        return ResponseEntity.noContent().build();
    }
}