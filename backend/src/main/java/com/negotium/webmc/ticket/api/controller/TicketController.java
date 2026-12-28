package com.negotium.webmc.ticket.api.controller;

import com.negotium.webmc.security.JwtClaims;
import com.negotium.webmc.ticket.api.dto.*;
import com.negotium.webmc.ticket.service.TicketService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/tickets")
public class TicketController {

    private final TicketService ticketService;

    public TicketController(TicketService ticketService) {
        this.ticketService = ticketService;
    }

    @PostMapping
    public ResponseEntity<TicketResponse> createTicket(
            @RequestBody CreateTicketRequest request,
            @AuthenticationPrincipal Jwt jwt
    ) {
        var ticket = ticketService.createTicket(
                JwtClaims.userId(jwt),
                request.subject(),
                request.body()
        );
        return ResponseEntity.status(HttpStatus.CREATED).body(TicketResponse.fromEntity(ticket));
    }

    @PostMapping("/{ticketId}/replies")
    public ResponseEntity<TicketReplyResponse> addReply(
            @PathVariable("ticketId") Long ticketId,
            @RequestBody CreateTicketReplyRequest request,
            @AuthenticationPrincipal Jwt jwt
    ) {
        var reply = ticketService.addReply(ticketId, JwtClaims.userId(jwt), request.body());
        return ResponseEntity.status(HttpStatus.CREATED).body(TicketReplyResponse.fromEntity(reply));
    }

    @PutMapping("/{ticketId}/status")
    public TicketResponse updateStatus(
            @PathVariable("ticketId") Long ticketId,
            @RequestBody UpdateTicketStatusRequest request
    ) {
        return TicketResponse.fromEntity(ticketService.updateStatus(ticketId, request.status()));
    }

    @GetMapping("/{ticketId}")
    public TicketResponse getTicket(@PathVariable("ticketId") Long ticketId) {
        return TicketResponse.fromEntity(ticketService.getTicket(ticketId));
    }

    @GetMapping("/{ticketId}/replies")
    public List<TicketReplyResponse> getReplies(@PathVariable("ticketId") Long ticketId) {
        return ticketService.getReplies(ticketId).stream()
                .map(TicketReplyResponse::fromEntity)
                .toList();
    }
}
