package ma.fieldops.backend.repository;

import ma.fieldops.backend.entity.Appointment;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.Instant;
import java.util.List;
import java.util.Optional;

public interface AppointmentRepository extends JpaRepository<Appointment,Long> {
    // agenda d'un commercial sur une période (avec le client chargé au meme temps)
    @EntityGraph(attributePaths = "customer")
    List<Appointment> findByAssignedToIdAndScheduledAtBetweenOrderByScheduledAtAsc(Long userId, Instant from ,Instant to);

    Optional<Appointment> findByIdAndAssignedToUsername(Long id,String username);

    //historiqye
    @EntityGraph(attributePaths = "customer")
    List<Appointment> findByCustomerIdOrderByScheduledAtDesc(Long userId);

    @EntityGraph(attributePaths = {"customer","assignedTo","createdBy"})
    @Query("""
                select a from Appointment a 
                where a.assignedTo.username=:username
                and a.scheduledAt >= :from
                and a.scheduledAt <= :to
                order by a.scheduledAt asc
            """)

    List<Appointment> findAgenda(@Param("username") String username,
                                 @Param("from") Instant from,
                                 @Param("to") Instant to);

    Long id(Long id);
}