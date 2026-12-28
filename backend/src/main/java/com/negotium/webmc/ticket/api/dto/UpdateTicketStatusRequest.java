package com.negotium.webmc.ticket.api.dto;

import com.negotium.webmc.ticket.model.TicketStatus;

public record UpdateTicketStatusRequest(
        TicketStatus status
) {
}
