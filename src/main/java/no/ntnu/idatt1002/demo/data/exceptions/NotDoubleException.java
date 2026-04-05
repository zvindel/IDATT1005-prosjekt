package no.ntnu.idatt1002.demo.data.exceptions;

/**
 * Exception that is thrown when a value is not a double
 */
public class NotDoubleException extends IllegalArgumentException{

    public NotDoubleException(String message){
      super(message);
    }
}
