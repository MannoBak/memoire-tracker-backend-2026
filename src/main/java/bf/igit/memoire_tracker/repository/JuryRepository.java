package bf.igit.memoire_tracker.repository;

import bf.igit.memoire_tracker.entity.Jury;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.util.List;

public interface JuryRepository extends JpaRepository<Jury, Long> {

    // Membres jury d'une soutenance
    List<Jury> findBySoutenancesId(Long soutenanceId);

    // Jurys d'un enseignant
    List<Jury> findByEnseignantId(Long enseignantId);

    // Vérifier si l'enseignant est déjà dans le jury de cette soutenance
    @Query("SELECT COUNT(j) > 0 FROM Jury j JOIN j.soutenances s " +
            "WHERE j.enseignant.id = :enseignantId AND s.id = :soutenanceId")
    boolean existsInSoutenance(
            @Param("enseignantId") Long enseignantId,
            @Param("soutenanceId") Long soutenanceId
    );
}