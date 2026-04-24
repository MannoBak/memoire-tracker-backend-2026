package bf.igit.memoire_tracker.security;

import bf.igit.memoire_tracker.entity.User;
import bf.igit.memoire_tracker.repository.UserRepository;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserDetailsServiceImpl implements UserDetailsService {

    private final UserRepository userRepository;

    // Constructeur manuel (pas de @RequiredArgsConstructor)
    public UserDetailsServiceImpl(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {

        User entity = userRepository.findByEmail(email)
                .orElseThrow(() -> new UsernameNotFoundException(
                        "Utilisateur introuvable : " + email));

        return org.springframework.security.core.userdetails.User
                .withUsername(entity.getEmail())
                .password(entity.getMotDePasse())
                .authorities(new SimpleGrantedAuthority(entity.getRole().name()))
                .build();
    }
}