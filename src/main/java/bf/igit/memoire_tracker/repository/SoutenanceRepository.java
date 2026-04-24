package bf.igit.memoire_tracker.repository;

import bf.igit.memoire_tracker.entity.Soutenance;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.time.LocalDateTime;
import java.util.List;

public interface SoutenanceRepository extends JpaRepository<Soutenance, Long> {

    // Soutenances d'une salle
    List<Soutenance> findBySalleId(Long salleId);

    // Soutenances entre deux dates
    List<Soutenance> findByDateHeureBetween(LocalDateTime debut, LocalDateTime fin);

    // Vérifier conflit de salle (même salle, même créneau)
    @Query("SELECT COUNT(s) > 0 FROM Soutenance s " +
            "WHERE s.salle.id = :salleId " +
            "AND s.dateHeure = :dateHeure " +
            "AND (:excludeId = -1 OR s.id <> :excludeId)")
    boolean existsConflitSalle(
            @Param("salleId") Long salleId,
            @Param("dateHeure") java.time.LocalDateTime dateHeure,
            @Param("excludeId") Long excludeId
    );

    // Soutenances d'un jury (enseignant)
    @Query("SELECT s FROM Soutenance s JOIN s.membres j " +
            "WHERE j.enseignant.id = :enseignantId")
    List<Soutenance> findByEnseignantJury(@Param("enseignantId") Long enseignantId);

    // Stats : moyenne générale des notes
    @Query("SELECT AVG(s.noteFinale) FROM Soutenance s WHERE s.noteFinale IS NOT NULL")
    Double moyenneGenerale();
}