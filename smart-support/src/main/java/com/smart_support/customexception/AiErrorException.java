package com.smart_support.customexception;

public class AiErrorException extends RuntimeException{
    public AiErrorException(String message){
        super(message);
    }
}
