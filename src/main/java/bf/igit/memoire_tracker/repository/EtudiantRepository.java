package bf.igit.memoire_tracker.repository;

import bf.igit.memoire_tracker.entity.Etudiant;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.util.List;
import java.util.Optional;

public interface EtudiantRepository extends JpaRepository<Etudiant, Long> {

    Optional<Etudiant> findByMatricule(String matricule);

    boolean existsByMatricule(String matricule);

    // Étudiants inscrits dans une filière donnée
    @Query("SELECT DISTINCT i.etudiant FROM Inscription i " +
            "WHERE i.niveau.filiere.id = :filiereId " +
            "AND i.statut = 'ACTIVE'")
    List<Etudiant> findActiveByFiliere(@Param("filiereId") Long filiereId);

    // Étudiants inscrits à un niveau donné
    @Query("SELECT DISTINCT i.etudiant FROM Inscription i " +
            "WHERE i.niveau.id = :niveauId " +
            "AND i.statut = 'ACTIVE'")
    List<Etudiant> findActiveByNiveau(@Param("niveauId") Long niveauId);

    // Étudiants inscrits pour une année donnée
    @Query("SELECT DISTINCT i.etudiant FROM Inscription i " +
            "WHERE i.anneeAcademique = :annee " +
            "AND i.statut = 'ACTIVE'")
    List<Etudiant> findActiveByAnnee(@Param("annee") String annee);

    // Recherche par nom, prénom ou matricule
    @Query("SELECT e FROM Etudiant e WHERE " +
            "LOWER(e.nom) LIKE LOWER(CONCAT('%', :q, '%')) OR " +
            "LOWER(e.prenom) LIKE LOWER(CONCAT('%', :q, '%')) OR " +
            "LOWER(e.matricule) LIKE LOWER(CONCAT('%', :q, '%'))")
    List<Etudiant> search(@Param("q") String q);
}