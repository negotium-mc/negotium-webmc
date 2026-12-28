package com.negotium.webmc.ticket.repository;

import com.negotium.webmc.ticket.model.Ticket;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

public interface TicketRepository extends JpaRepository<Ticket, Long> {

    @Modifying
    @Transactional
    @Query(
            value = """
                    UPDATE tickets
                    SET status = :status
                    WHERE id = :ticketId
                    """,
            nativeQuery = true
    )
    int updateStatus(@Param("ticketId") Long ticketId, @Param("status") String status);

    @Query("SELECT t FROM Ticket t JOIN FETCH t.author WHERE t.id = :ticketId")
    Optional<Ticket> findTicketWithAuthor(@Param("ticketId") Long ticketId);
}
