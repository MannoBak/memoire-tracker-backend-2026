package bf.igit.memoire_tracker.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class NiveauRequest {

    @NotBlank(message = "Le code est obligatoire")
    private String code;

    @NotBlank(message = "L'intitulé est obligatoire")
    private String intitule;

    @NotNull(message = "L'ordre est obligatoire")
    private Integer ordre;

    @NotNull(message = "La filière est obligatoire")
    private Long filiereId;
}