package bf.igit.memoire_tracker.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class MemoireRequest {

    @NotBlank(message = "Le titre est obligatoire")
    private String titre;

    private String description;
    private String motsCles;

    @NotBlank(message = "L'année académique est obligatoire")
    private String anneeAcademique;

    private String thematique;
    private String resume;

    @NotNull private Long etudiantId;
    @NotNull private Long encadrantId;
}