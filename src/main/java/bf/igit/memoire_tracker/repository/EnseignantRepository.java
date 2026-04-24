package bf.igit.memoire_tracker.repository;

import bf.igit.memoire_tracker.entity.Enseignant;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.util.List;

public interface EnseignantRepository extends JpaRepository<Enseignant, Long> {

    List<Enseignant> findBySpecialite(String specialite);

    List<Enseignant> findByGrade(String grade);

    // Recherche par nom, prénom ou spécialité
    @Query("SELECT e FROM Enseignant e WHERE " +
            "LOWER(e.nom) LIKE LOWER(CONCAT('%', :q, '%')) OR " +
            "LOWER(e.prenom) LIKE LOWER(CONCAT('%', :q, '%')) OR " +
            "LOWER(e.specialite) LIKE LOWER(CONCAT('%', :q, '%'))")
    List<Enseignant> search(@Param("q") String q);

    // Top encadrants (pour le dashboard stats)
    @Query("SELECT e.nom, e.prenom, e.specialite, COUNT(m) AS total " +
            "FROM Enseignant e " +
            "JOIN e.memoiresEncadres m " +
            "GROUP BY e.id, e.nom, e.prenom, e.specialite " +
            "ORDER BY total DESC")
    List<Object[]> topEncadrants();
}