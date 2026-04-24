package bf.igit.memoire_tracker.controller;

import bf.igit.memoire_tracker.dto.request.MemoireRequest;
import bf.igit.memoire_tracker.dto.response.MemoireResponse;
import bf.igit.memoire_tracker.entity.Memoire;
import bf.igit.memoire_tracker.service.MemoireService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import java.io.IOException;
import java.util.List;

@RestController
@RequestMapping("/api/memoires")
@RequiredArgsConstructor
@CrossOrigin(origins = "http://localhost:4200")
public class MemoireController {

    private final MemoireService memoireService;

    @GetMapping
    public List<MemoireResponse> getAll() { return memoireService.findAll(); }

    @GetMapping("/{id}")
    public ResponseEntity<MemoireResponse> getById(@PathVariable Long id) {
        return ResponseEntity.ok(memoireService.findById(id));
    }

    @GetMapping("/etudiant/{etudiantId}")
    public List<MemoireResponse> getByEtudiant(@PathVariable Long etudiantId) {
        return memoireService.findByEtudiant(etudiantId);
    }

    @GetMapping("/encadrant/{encadrantId}")
    public List<MemoireResponse> getByEncadrant(@PathVariable Long encadrantId) {
        return memoireService.findByEncadrant(encadrantId);
    }

    @GetMapping("/rechercher")
    public List<MemoireResponse> rechercher(
            @RequestParam(required = false) String titre,
            @RequestParam(required = false) String annee,
            @RequestParam(required = false) String thematique,
            @RequestParam(required = false) String motsCles,
            @RequestParam(required = false) Long encadrantId) {
        return memoireService.rechercher(titre, annee, thematique, motsCles, encadrantId);
    }

    @PostMapping
    @PreAuthorize("hasAnyAuthority('ADMINISTRATEUR', 'ETUDIANT')")
    public ResponseEntity<MemoireResponse> create(@Valid @RequestBody MemoireRequest req) {
        return ResponseEntity.ok(memoireService.create(req));
    }

    @PostMapping("/{id}/upload-pdf")
    @PreAuthorize("hasAnyAuthority('ADMINISTRATEUR', 'ETUDIANT')")
    public ResponseEntity<MemoireResponse> uploadPdf(@PathVariable Long id,
                                                     @RequestParam MultipartFile file)
            throws IOException {
        return ResponseEntity.ok(memoireService.uploadPdf(id, file));
    }

    @PatchMapping("/{id}/statut")
    @PreAuthorize("hasAuthority('ADMINISTRATEUR')")
    public ResponseEntity<MemoireResponse> changerStatut(@PathVariable Long id,
                                                         @RequestParam Memoire.Statut statut) {
        return ResponseEntity.ok(memoireService.changerStatut(id, statut));
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasAnyAuthority('ADMINISTRATEUR', 'ETUDIANT')")
    public ResponseEntity<MemoireResponse> update(@PathVariable Long id,
                                                  @Valid @RequestBody MemoireRequest req) {
        return ResponseEntity.ok(memoireService.update(id, req));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasAuthority('ADMINISTRATEUR')")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        memoireService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
