package com.smart_support.dto;

import com.smart_support.enumclass.TicketPriority;
import lombok.Data;

@Data
public class AiResponse{

    private TicketPriority priority;
    private String automatedReply;
    private String briefReasoning;
}
