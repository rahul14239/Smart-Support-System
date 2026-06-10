package com.smart_support.controller;

import com.smart_support.dto.RequestTicket;
import com.smart_support.dto.TicketResponse;
import com.smart_support.dto.TicketStatusDto;
import com.smart_support.entity.Ticket;
import com.smart_support.service.TicketService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/tickets")
@RequiredArgsConstructor
public class TicketController {

    private final TicketService ticketService;

    @PostMapping("/create-ticket")
    public ResponseEntity<TicketResponse> createTicket(@RequestBody RequestTicket ticket){
        return ResponseEntity.ok(ticketService.createTicket(ticket));
    }

    @GetMapping("/get-all-tickets")
    public ResponseEntity<List<TicketResponse>> getAllTickets(){
        return ResponseEntity.ok(ticketService.getAllTickets());
    }

    @GetMapping("/ticket/{id}")
    public ResponseEntity<TicketResponse> getTicketById(@PathVariable Long id){
        return ResponseEntity.ok(ticketService.getTicketById(id));
    }

    @PutMapping("/{id}/status")
    public ResponseEntity<TicketStatusDto> updateTicketStatus(@PathVariable Long id, @RequestBody TicketStatusDto statusDto){
        TicketStatusDto updatedStatus = ticketService.updateTicketStatus(id, statusDto);
        return ResponseEntity.ok(updatedStatus);
    }
}
