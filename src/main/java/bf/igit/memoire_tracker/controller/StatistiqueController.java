package bf.igit.memoire_tracker.controller;


import bf.igit.memoire_tracker.dto.response.StatistiqueResponse;
import bf.igit.memoire_tracker.service.StatistiqueService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/statistiques")
@RequiredArgsConstructor
@CrossOrigin(origins = "http://localhost:4200")
public class StatistiqueController {

    private final StatistiqueService statistiqueService;

    @GetMapping
    public ResponseEntity<StatistiqueResponse> getStats() {
        return ResponseEntity.ok(statistiqueService.getStats());
    }
}