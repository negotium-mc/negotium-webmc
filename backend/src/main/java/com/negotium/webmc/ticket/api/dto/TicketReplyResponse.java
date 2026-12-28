package com.negotium.webmc.ticket.api.dto;

import com.negotium.webmc.ticket.model.TicketReply;

import java.time.Instant;

public record TicketReplyResponse(
        Long id,
        String body,
        Instant createdAt,
        String author
) {
    public static TicketReplyResponse fromEntity(TicketReply reply) {
        return new TicketReplyResponse(
                reply.getId(),
                reply.getBody(),
                reply.getCreatedAt(),
                reply.getAuthor().getNickname()
        );
    }
}
