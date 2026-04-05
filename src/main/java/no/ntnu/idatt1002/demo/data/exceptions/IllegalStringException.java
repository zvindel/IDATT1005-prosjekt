package no.ntnu.idatt1002.demo.data.exceptions;

/**
 * Exception that is thrown when a string is not valid
 */
public class IllegalStringException extends IllegalArgumentException{
  public IllegalStringException(String message){
    super(message);
  }
}
