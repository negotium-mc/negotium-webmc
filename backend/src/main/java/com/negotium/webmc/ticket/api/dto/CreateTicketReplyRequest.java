package com.negotium.webmc.ticket.api.dto;

public record CreateTicketReplyRequest(
        Long authorId,
        String body
) {
}
