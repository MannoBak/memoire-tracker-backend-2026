package bf.igit.memoire_tracker.repository;

import bf.igit.memoire_tracker.entity.Institut;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface InstitutRepository extends JpaRepository<Institut, Long> {

    Optional<Institut> findByCode(String code);

    boolean existsByCode(String code);

    boolean existsByNom(String nom);
}