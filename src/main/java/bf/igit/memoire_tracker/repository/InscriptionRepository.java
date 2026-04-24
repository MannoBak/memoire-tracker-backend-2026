package bf.igit.memoire_tracker.repository;

import bf.igit.memoire_tracker.entity.Inscription;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.util.List;
import java.util.Optional;

public interface InscriptionRepository extends JpaRepository<Inscription, Long> {

    // Toutes les inscriptions d'un étudiant
    List<Inscription> findByEtudiantId(Long etudiantId);

    // Inscriptions d'un étudiant pour une année
    List<Inscription> findByEtudiantIdAndAnneeAcademique(Long etudiantId, String annee);

    // Inscription active d'un étudiant
    Optional<Inscription> findByEtudiantIdAndStatut(
            Long etudiantId, Inscription.Statut statut
    );

    // Toutes les inscriptions d'un niveau pour une année
    List<Inscription> findByNiveauIdAndAnneeAcademique(Long niveauId, String annee);

    // Toutes les inscriptions actives d'une filière
    @Query("SELECT i FROM Inscription i " +
            "WHERE i.niveau.filiere.id = :filiereId " +
            "AND i.statut = 'ACTIVE'")
    List<Inscription> findActiveByFiliere(@Param("filiereId") Long filiereId);

    // Vérifier doublon
    boolean existsByEtudiantIdAndNiveauIdAndAnneeAcademique(
            Long etudiantId, Long niveauId, String annee
    );

    // Stats : nombre d'inscriptions par année
    @Query("SELECT i.anneeAcademique, COUNT(i) FROM Inscription i " +
            "GROUP BY i.anneeAcademique ORDER BY i.anneeAcademique DESC")
    List<Object[]> countByAnnee();

    // Stats : nombre d'inscriptions par filière pour une année
    @Query("SELECT i.niveau.filiere.intitule, COUNT(i) FROM Inscription i " +
            "WHERE i.anneeAcademique = :annee " +
            "GROUP BY i.niveau.filiere.intitule")
    List<Object[]> countByFiliereForAnnee(@Param("annee") String annee);
}