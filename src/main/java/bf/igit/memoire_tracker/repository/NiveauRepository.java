package bf.igit.memoire_tracker.repository;

import bf.igit.memoire_tracker.entity.Niveau;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.util.List;

public interface NiveauRepository extends JpaRepository<Niveau, Long> {

    // Niveaux d'une filière triés par ordre
    List<Niveau> findByFiliereIdOrderByOrdreAsc(Long filiereId);

    // Vérifier doublon (même code dans la même filière)
    boolean existsByCodeAndFiliereId(String code, Long filiereId);

    // Niveaux d'un institut entier
    @Query("SELECT n FROM Niveau n WHERE n.filiere.institut.id = :institutId " +
            "ORDER BY n.filiere.intitule ASC, n.ordre ASC")
    List<Niveau> findByInstitutId(@Param("institutId") Long institutId);
}