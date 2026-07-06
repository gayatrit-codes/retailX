package main.java.com.retailx.common.exception;

/**
 * Exception handling class for RetailX
 */
public class RetailXException extends RuntimeException{
    RetailXException(String message) {
        super(message);
    }
    RetailXException(String message, Throwable cause){
        super(message, cause);
    }
}