package bf.igit.memoire_tracker.repository;

import bf.igit.memoire_tracker.entity.Filiere;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.util.List;
import java.util.Optional;

public interface FiliereRepository extends JpaRepository<Filiere, Long> {

    Optional<Filiere> findByCode(String code);

    boolean existsByCode(String code);

    // Filières d'un institut
    List<Filiere> findByInstitutId(Long institutId);

    // Filières d'un institut triées par intitulé
    List<Filiere> findByInstitutIdOrderByIntituleAsc(Long institutId);

    // Recherche par intitulé ou code
    @Query("SELECT f FROM Filiere f WHERE " +
            "LOWER(f.intitule) LIKE LOWER(CONCAT('%', :q, '%')) OR " +
            "LOWER(f.code) LIKE LOWER(CONCAT('%', :q, '%'))")
    List<Filiere> search(@Param("q") String q);

    // Statistiques : nombre de mémoires par filière
    @Query("SELECT f.intitule, COUNT(m) FROM Filiere f " +
            "JOIN f.niveaux n " +
            "JOIN n.inscriptions i " +
            "JOIN i.etudiant e " +
            "JOIN e.memoires m " +
            "GROUP BY f.intitule")
    List<Object[]> countMemoiresByFiliere();
}