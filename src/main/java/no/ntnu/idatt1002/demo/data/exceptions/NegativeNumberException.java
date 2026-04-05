package no.ntnu.idatt1002.demo.data.exceptions;

/**
 * Exception that is thrown when a negative number is given
 */
public class NegativeNumberException extends IllegalArgumentException{

  public NegativeNumberException(String message){
    super(message);
  }
}
