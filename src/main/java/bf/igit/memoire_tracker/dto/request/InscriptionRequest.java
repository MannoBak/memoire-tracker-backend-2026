package bf.igit.memoire_tracker.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class InscriptionRequest {

    @NotNull private Long etudiantId;
    @NotNull private Long niveauId;

    @NotBlank(message = "L'année académique est obligatoire")
    private String anneeAcademique;
}