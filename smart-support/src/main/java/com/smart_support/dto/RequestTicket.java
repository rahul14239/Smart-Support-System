package com.smart_support.dto;

import com.smart_support.enumclass.TicketPriority;
import lombok.Data;

@Data
public class RequestTicket {

    private String title;

    private String description;

    private TicketPriority priority;
}
