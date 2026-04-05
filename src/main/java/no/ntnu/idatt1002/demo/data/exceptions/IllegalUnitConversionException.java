package no.ntnu.idatt1002.demo.data.exceptions;

/**
 * Exception that is thrown when a unit conversion is not possible
 */
public class IllegalUnitConversionException extends IllegalArgumentException{

  public IllegalUnitConversionException(String msg){
    super(msg);
  }
}
