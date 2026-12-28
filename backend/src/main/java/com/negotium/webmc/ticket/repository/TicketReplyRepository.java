package com.negotium.webmc.ticket.repository;

import com.negotium.webmc.ticket.model.TicketReply;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface TicketReplyRepository extends JpaRepository<TicketReply, Long> {

    @Query("""
            SELECT r FROM TicketReply r
            JOIN FETCH r.author
            WHERE r.ticket.id = :ticketId
            ORDER BY r.createdAt ASC, r.id ASC
            """)
    List<TicketReply> findByTicketIdWithAuthor(@Param("ticketId") Long ticketId);
}
