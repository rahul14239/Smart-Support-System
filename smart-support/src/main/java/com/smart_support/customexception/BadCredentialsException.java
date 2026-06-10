package com.smart_support.customexception;

public class BadCredentialsException extends RuntimeException {

   public BadCredentialsException(String message){
       super(message);
   }
}
