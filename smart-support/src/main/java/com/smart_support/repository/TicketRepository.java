package com.smart_support.repository;

import com.smart_support.entity.Ticket;
import com.smart_support.entity.User;
import com.smart_support.enumclass.TicketStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface TicketRepository extends JpaRepository<Ticket,Long> {

    List<Ticket> findByCreatedBy(User user);

    List<Ticket> findByStatus(TicketStatus status);

    List<Ticket> findByCreatedByAndStatus(User user, TicketStatus status);
}
