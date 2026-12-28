package com.negotium.webmc.ticket.api.dto;

import com.negotium.webmc.ticket.model.Ticket;
import com.negotium.webmc.ticket.model.TicketStatus;

import java.time.Instant;

public record TicketResponse(
        Long id,
        String subject,
        String body,
        TicketStatus status,
        Instant createdAt,
        String author
) {
    public static TicketResponse fromEntity(Ticket ticket) {
        return new TicketResponse(
                ticket.getId(),
                ticket.getSubject(),
                ticket.getBody(),
                ticket.getStatus(),
                ticket.getCreatedAt(),
                ticket.getAuthor().getNickname()
        );
    }
}
