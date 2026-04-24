package bf.igit.memoire_tracker.dto.request;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class SalleRequest {

    @NotBlank(message = "Le nom est obligatoire")
    private String nom;

    private Integer capacite;
    private String localisation;
    private Boolean disponible = true;
}