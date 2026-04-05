package no.ntnu.idatt1002.demo.data.exceptions;

/**
 * Exception that is thrown when an illegal unit is given
 */
public class IllegalUnitException extends IllegalArgumentException{

  public IllegalUnitException(String msg){
    super(msg);
  }
}
