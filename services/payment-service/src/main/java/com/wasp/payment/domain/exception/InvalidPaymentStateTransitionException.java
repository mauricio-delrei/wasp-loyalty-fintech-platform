package com.wasp.payment.domain.exception;

public class InvalidPaymentStateTransitionException extends RuntimeException{

    public InvalidPaymentStateTransitionException(String message){
        super(message);
    }
    
}
