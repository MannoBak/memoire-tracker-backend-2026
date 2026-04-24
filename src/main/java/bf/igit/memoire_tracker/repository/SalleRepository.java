package bf.igit.memoire_tracker.repository;

import bf.igit.memoire_tracker.entity.Salle;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.time.LocalDateTime;
import java.util.List;

public interface SalleRepository extends JpaRepository<Salle, Long> {

    List<Salle> findByDisponibleTrue();

    boolean existsByNom(String nom);

    // Salles libres à un créneau donné
    @Query("SELECT s FROM Salle s WHERE s.disponible = true " +
            "AND s.id NOT IN (" +
            "  SELECT so.salle.id FROM Soutenance so WHERE so.dateHeure = :dateHeure" +
            ")")
    List<Salle> findDisponiblesAt(@Param("dateHeure") LocalDateTime dateHeure);
}