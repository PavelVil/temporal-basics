package com.github.pavelvil.ticketservice.controller;

import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/internal/tickets")
@Slf4j
public class TicketController {

    @PostMapping("/{id}/reserve")
    public ResponseEntity<String> reserve(@PathVariable String id) {
        log.info("[ticket-service] Reserving ticket: {}", id);
        return ResponseEntity.ok("Ticket reserved");
    }

    @PostMapping("/{id}/finalize")
    public ResponseEntity<String> finalizeBooking(@PathVariable String id) {
        log.info("[ticket-service] Finalizing ticket: {}", id);
        return ResponseEntity.ok("Ticket finalized");
    }
}
