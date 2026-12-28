package com.negotium.webmc.ticket.service;

import com.negotium.webmc.ticket.model.Ticket;
import com.negotium.webmc.ticket.model.TicketReply;
import com.negotium.webmc.ticket.model.TicketStatus;
import com.negotium.webmc.ticket.repository.TicketReplyRepository;
import com.negotium.webmc.ticket.repository.TicketRepository;
import com.negotium.webmc.user.model.User;
import com.negotium.webmc.user.repository.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.NoSuchElementException;

@Service
public class TicketService {

    private final TicketRepository ticketRepository;
    private final TicketReplyRepository ticketReplyRepository;
    private final UserRepository userRepository;

    public TicketService(
            TicketRepository ticketRepository,
            TicketReplyRepository ticketReplyRepository,
            UserRepository userRepository
    ) {
        this.ticketRepository = ticketRepository;
        this.ticketReplyRepository = ticketReplyRepository;
        this.userRepository = userRepository;
    }

    @Transactional
    public Ticket createTicket(Long authorId, String subject, String body) {
        if (subject == null || subject.isBlank()) {
            throw new IllegalArgumentException("Field subject must not be empty");
        }
        if (body == null || body.isBlank()) {
            throw new IllegalArgumentException("Field body must not be empty");
        }
        if (authorId == null) {
            throw new IllegalArgumentException("Field authorId must not be null");
        }

        User author = userRepository.findById(authorId)
                .orElseThrow(() -> new NoSuchElementException("User not found: " + authorId));

        Ticket ticket = new Ticket();
        ticket.setAuthor(author);
        ticket.setSubject(subject.trim());
        ticket.setBody(body);
        return ticketRepository.save(ticket);
    }

    @Transactional
    public TicketReply addReply(Long ticketId, Long authorId, String body) {
        if (body == null || body.isBlank()) {
            throw new IllegalArgumentException("Field body must not be empty");
        }
        if (authorId == null) {
            throw new IllegalArgumentException("Field authorId must not be null");
        }

        Ticket ticket = ticketRepository.findById(ticketId)
                .orElseThrow(() -> new NoSuchElementException("Ticket not found: " + ticketId));
        if (ticket.getStatus() == TicketStatus.CLOSED) {
            throw new IllegalStateException("Cannot reply to a closed ticket");
        }

        User author = userRepository.findById(authorId)
                .orElseThrow(() -> new NoSuchElementException("User not found: " + authorId));

        TicketReply reply = new TicketReply();
        reply.setTicket(ticket);
        reply.setAuthor(author);
        reply.setBody(body);
        return ticketReplyRepository.save(reply);
    }

    @Transactional
    public Ticket updateStatus(Long ticketId, TicketStatus status) {
        if (status == null) {
            throw new IllegalArgumentException("Field status must not be null");
        }

        int updated = ticketRepository.updateStatus(ticketId, status.getDbValue());
        if (updated == 0) {
            throw new NoSuchElementException("Ticket not found: " + ticketId);
        }

        return ticketRepository.findTicketWithAuthor(ticketId)
                .orElseThrow(() -> new NoSuchElementException("Ticket not found: " + ticketId));
    }

    @Transactional(readOnly = true)
    public Ticket getTicket(Long ticketId) {
        return ticketRepository.findTicketWithAuthor(ticketId)
                .orElseThrow(() -> new NoSuchElementException("Ticket not found: " + ticketId));
    }

    @Transactional(readOnly = true)
    public List<TicketReply> getReplies(Long ticketId) {
        return ticketReplyRepository.findByTicketIdWithAuthor(ticketId);
    }
}
