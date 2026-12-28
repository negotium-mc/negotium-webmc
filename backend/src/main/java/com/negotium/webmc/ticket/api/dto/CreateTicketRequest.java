package com.negotium.webmc.ticket.api.dto;

public record CreateTicketRequest(
        Long authorId,
        String subject,
        String body
) {
}
