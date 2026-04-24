package bf.igit.memoire_tracker.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class JuryRequest {

    @NotNull(message = "L'enseignant est obligatoire")
    private Long enseignantId;

    @NotNull(message = "La soutenance est obligatoire")
    private Long soutenanceId;

    @NotBlank(message = "Le rôle est obligatoire")
    private String roleJury; // Ex: PRESIDENT, RAPPORTEUR, MEMBRE
}