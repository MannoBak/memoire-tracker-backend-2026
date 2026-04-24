package bf.igit.memoire_tracker.service;


import bf.igit.memoire_tracker.dto.request.*;
import bf.igit.memoire_tracker.dto.response.AuthResponse;
import bf.igit.memoire_tracker.entity.*;
import bf.igit.memoire_tracker.repository.*;
import bf.igit.memoire_tracker.security.JwtService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.*;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final UserRepository userRepository;
    private final EtudiantRepository etudiantRepository;
    private final EnseignantRepository enseignantRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;
    private final AuthenticationManager authManager;

    public AuthResponse login(LoginRequest request) {
        authManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        request.getEmail(), request.getMotDePasse()
                )
        );
        User user = userRepository.findByEmail(request.getEmail())
                .orElseThrow(() -> new RuntimeException("Utilisateur introuvable"));

        String token = jwtService.generateToken(user.getEmail(), user.getRole().name());
        return new AuthResponse(token, user.getId(), user.getNom(),
                user.getPrenom(), user.getEmail(), user.getRole());
    }

    public AuthResponse register(RegisterRequest request) {
        if (userRepository.existsByEmail(request.getEmail()))
            throw new RuntimeException("Email déjà utilisé");

        String encoded = passwordEncoder.encode(request.getMotDePasse());

        User saved;

        if (request.getRole() == User.Role.ETUDIANT) {
            if (request.getMatricule() != null &&
                    etudiantRepository.existsByMatricule(request.getMatricule()))
                throw new RuntimeException("Matricule déjà utilisé");

            Etudiant e = new Etudiant();
            e.setNom(request.getNom());
            e.setPrenom(request.getPrenom());
            e.setEmail(request.getEmail());
            e.setMotDePasse(encoded);
            e.setRole(User.Role.ETUDIANT);
            e.setMatricule(request.getMatricule());
            saved = etudiantRepository.save(e);

        } else if (request.getRole() == User.Role.ENSEIGNANT) {
            Enseignant en = new Enseignant();
            en.setNom(request.getNom());
            en.setPrenom(request.getPrenom());
            en.setEmail(request.getEmail());
            en.setMotDePasse(encoded);
            en.setRole(User.Role.ENSEIGNANT);
            en.setGrade(request.getGrade());
            en.setSpecialite(request.getSpecialite());
            saved = enseignantRepository.save(en);

        } else {
            User u = new User();
            u.setNom(request.getNom());
            u.setPrenom(request.getPrenom());
            u.setEmail(request.getEmail());
            u.setMotDePasse(encoded);
            u.setRole(request.getRole());
            saved = userRepository.save(u);
        }

        String token = jwtService.generateToken(saved.getEmail(), saved.getRole().name());
        return new AuthResponse(token, saved.getId(), saved.getNom(),
                saved.getPrenom(), saved.getEmail(), saved.getRole());
    }
}