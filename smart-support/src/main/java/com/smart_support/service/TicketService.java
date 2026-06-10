package com.smart_support.service;

import com.smart_support.customexception.TicketNotFoundException;
import com.smart_support.customexception.UserNotFoundException;
import com.smart_support.dto.AiResponse;
import com.smart_support.dto.RequestTicket;
import com.smart_support.dto.TicketResponse;
import com.smart_support.dto.TicketStatusDto;
import com.smart_support.entity.Ticket;
import com.smart_support.entity.User;
import com.smart_support.enumclass.TicketStatus;
import com.smart_support.repository.TicketRepository;
import com.smart_support.repository.UserRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class TicketService {
    private final TicketRepository ticketRepository;
    private final UserRepository userRepository;


    public TicketResponse createTicket(RequestTicket ticket){
        String userEmail = SecurityContextHolder.getContext().getAuthentication().getName();

        User currentuser = userRepository.findByEmail(userEmail)
                .orElseThrow(()->new UserNotFoundException("User does not exist"));

        Ticket newTicket = new Ticket();
        newTicket.setTitle(ticket.getTitle());
        newTicket.setDescription(ticket.getDescription());
        newTicket.setStatus(TicketStatus.OPEN);



        newTicket.setPriority(ticket.getPriority());
        newTicket.setCreatedAt(LocalDateTime.now());
        newTicket.setCreatedBy(currentuser);

       Ticket savedTicket = ticketRepository.save(newTicket);

       TicketResponse response = new TicketResponse();

       response.setStatus(savedTicket.getStatus());
       response.setTicketId(savedTicket.getId());
       response.setAiResponseForTicket(savedTicket.getAiResponseNotes());
       response.setPriority(savedTicket.getPriority());
       response.setTitle(savedTicket.getTitle());

        return response;
    }

    public List<TicketResponse> getAllTickets() {
        return ticketRepository.findAll().stream()
                .map(ticket -> {
                    TicketResponse res = new TicketResponse();
                    res.setTicketId(ticket.getId());
                    res.setTitle(ticket.getTitle());
                  //  res.setDescription(ticket.getDescription());
                    res.setStatus(ticket.getStatus());
                    return res;
                })
                .collect(Collectors.toList());
    }

    public TicketResponse getTicketById(Long id){
        Ticket ticket = ticketRepository.findById(id)
                .orElseThrow(()-> new TicketNotFoundException("Ticket is not found with the given " + id));

        TicketResponse ticketResponse = new TicketResponse();
        ticketResponse.setTicketId(id);
      //  ticketResponse.setDescription(ticket.getDescription());
        ticketResponse.setTitle(ticket.getTitle());
        ticketResponse.setStatus(ticket.getStatus());

        return ticketResponse;
    }

    @Transactional
    public TicketStatusDto updateTicketStatus(Long id, TicketStatusDto statusDto){
        Ticket ticket = ticketRepository.findById(id)
                .orElseThrow(()->new TicketNotFoundException("Ticket is not found with the given " + id));

        TicketStatus currentStatus = ticket.getStatus();
        TicketStatus requestedStatus = statusDto.getStatus();

        if (currentStatus.getNextState() != requestedStatus){
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    String.format("Invalid transition. %s can only move to %s", currentStatus, currentStatus.getNextState())
            );
        }

        ticket.setStatus(requestedStatus);
        ticketRepository.save(ticket); // Persist updated status

        TicketStatusDto responseDto = new TicketStatusDto();
        responseDto.setStatus(requestedStatus);
        return responseDto;
    }
}
