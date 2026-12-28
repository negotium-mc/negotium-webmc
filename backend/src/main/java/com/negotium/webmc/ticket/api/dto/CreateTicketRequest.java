package com.negotium.webmc.ticket.api.dto;

public record CreateTicketRequest(
        String subject,
        String body
) {
}
