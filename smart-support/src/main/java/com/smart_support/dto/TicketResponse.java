package com.smart_support.dto;

import com.smart_support.enumclass.TicketPriority;
import com.smart_support.enumclass.TicketStatus;
import lombok.Data;

@Data
public class TicketResponse {

    private Long ticketId;
    private String title;
    private TicketStatus status;
    private TicketPriority priority;
    private String aiResponseForTicket;
}
