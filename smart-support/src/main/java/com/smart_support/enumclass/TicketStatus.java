package com.smart_support.enumclass;

public enum TicketStatus {
    OPEN,
    IN_PROGRESS,
    RESOLVED,
    CLOSED;

    public TicketStatus getNextState(){
        return switch (this){
            case OPEN -> IN_PROGRESS;
            case IN_PROGRESS -> RESOLVED;
            case RESOLVED -> CLOSED;
            case CLOSED -> null;
        };
    }


}
