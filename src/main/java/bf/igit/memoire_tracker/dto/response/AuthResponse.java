package bf.igit.memoire_tracker.dto.response;


import bf.igit.memoire_tracker.entity.User;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class AuthResponse {
    private String token;
    private Long id;
    private String nom;
    private String prenom;
    private String email;
    private User.Role role;
}