package bf.igit.memoire_tracker.dto.request;

import jakarta.validation.constraints.NotNull;
import lombok.Data;
import java.time.LocalDateTime;
import java.util.List;

@Data
public class SoutenanceRequest {

    @NotNull private LocalDateTime dateHeure;
    @NotNull private Long salleId;
    @NotNull private Long memoireId;

    private Double noteFinale;
    private List<Long> juryIds; // ids des Jury
}
