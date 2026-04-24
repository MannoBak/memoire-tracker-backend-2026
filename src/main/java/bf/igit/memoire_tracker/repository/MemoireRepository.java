package bf.igit.memoire_tracker.repository;

import bf.igit.memoire_tracker.entity.Memoire;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.util.List;

public interface MemoireRepository extends JpaRepository<Memoire, Long> {

    // Par statut
    List<Memoire> findByStatut(Memoire.Statut statut);

    // Par étudiant
    List<Memoire> findByEtudiantId(Long etudiantId);

    // Par encadrant
    List<Memoire> findByEncadrantId(Long encadrantId);

    // Par année académique
    List<Memoire> findByAnneeAcademique(String annee);

    // Moteur de recherche multicritères
    @Query("SELECT m FROM Memoire m WHERE " +
            "m.statut = 'VALIDE' AND " +
            "(:titre IS NULL OR LOWER(m.titre) LIKE LOWER(CONCAT('%', :titre, '%'))) AND " +
            "(:annee IS NULL OR m.anneeAcademique = :annee) AND " +
            "(:thematique IS NULL OR LOWER(m.thematique) LIKE LOWER(CONCAT('%', :thematique, '%'))) AND " +
            "(:motsCles IS NULL OR LOWER(m.motsCles) LIKE LOWER(CONCAT('%', :motsCles, '%'))) AND " +
            "(:encadrantId IS NULL OR m.encadrant.id = :encadrantId)")
    List<Memoire> rechercher(
            @Param("titre") String titre,
            @Param("annee") String annee,
            @Param("thematique") String thematique,
            @Param("motsCles") String motsCles,
            @Param("encadrantId") Long encadrantId
    );

    // Mémoires par filière
    @Query("SELECT m FROM Memoire m " +
            "JOIN m.etudiant e " +
            "JOIN e.inscriptions i " +
            "WHERE i.niveau.filiere.id = :filiereId " +
            "AND i.statut = 'ACTIVE'")
    List<Memoire> findByFiliere(@Param("filiereId") Long filiereId);

    // Stats : nombre de mémoires par année
    @Query("SELECT m.anneeAcademique, COUNT(m) FROM Memoire m " +
            "GROUP BY m.anneeAcademique ORDER BY m.anneeAcademique DESC")
    List<Object[]> countByAnnee();

    // Stats : nombre de mémoires par filière
    // Via l'encadrant — plus simple et fiable
    @Query("SELECT m.thematique, COUNT(m) FROM Memoire m " +
            "WHERE m.thematique IS NOT NULL " +
            "GROUP BY m.thematique ORDER BY COUNT(m) DESC")
    List<Object[]> countByFiliere();

    // Stats : moyenne des notes
    @Query("SELECT i.niveau.filiere.intitule, AVG(s.noteFinale) " +
            "FROM Soutenance s " +
            "JOIN s.memoire m " +
            "JOIN m.etudiant e " +
            "JOIN e.inscriptions i " +
            "WHERE s.noteFinale IS NOT NULL " +
            "AND i.statut = 'ACTIVE' " +
            "GROUP BY i.niveau.filiere.intitule")
    List<Object[]> avgNoteByFiliere();
}