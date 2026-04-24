package bf.igit.memoire_tracker.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import bf.igit.memoire_tracker.entity.Filiere;

@Data
public class FiliereRequest {

    @NotBlank(message = "Le code est obligatoire")
    private String code;

    @NotBlank(message = "L'intitulé est obligatoire")
    private String intitule;

    private String description;

    @NotNull(message = "L'institut est obligatoire")
    private Long institutId;

    @NotNull(message = "Le cycle est obligatoire")
    private Filiere.Cycle cycle;
}
