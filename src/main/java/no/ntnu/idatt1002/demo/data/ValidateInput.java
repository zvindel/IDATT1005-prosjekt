package no.ntnu.idatt1002.demo.data;

import javafx.scene.control.Alert;
import javafx.scene.control.DialogPane;
import no.ntnu.idatt1002.demo.data.exceptions.*;

import java.util.List;

/**
 * Utility class for validating various types of input, including strings, numeric values, and units.
 * It also provides conversion functions for common unit types.
 */
public class ValidateInput {
  private static final String STRING_PATTERN = "^[a-zA-Z\\sÆØÅæøå]+$";
  private static final String DOUBLE_PATTERN = "^\\d+$";
  private static final List<String> GRAM_UNITS = List.of("Gram", "G");
  private static final List<String> KG_UNITS = List.of("Kg", "Kilo");
  private static final List<String> DL_UNITS = List.of("Dl", "Decilitre");
  private static final List<String> LITRE_UNITS = List.of("L", "Litre", "Liter");
  private static final List<String> STK_UNITS = List.of("stk", "Piece", "Pieces");
  private  static final List<String> UNITS = List.of("Gram", "G","Kg", "Kilo","Dl", "L", "Litre", "Liter", "Stk", "Piece", "Pieces");

  /**
   * Private constructor to prevent instantiation of the utility class.
   */
  private ValidateInput() {

  }

  /**
   * Validates and parses a string input according to a predefined pattern.
   *
   * @param stringInput the string to validate
   * @return the parsed and formatted string
   * @throws IllegalStringException if the input does not match the expected pattern
   */
  public static String validateString(String stringInput) {
    if (stringInput.matches(STRING_PATTERN)) {
      return parseString(stringInput);
    } else {
      throw new IllegalStringException("String must be a string");
    }
  }

  /**
   * Validates a given string to ensure it represents a positive number.
   *
   * @param amount the string to validate
   * @return the parsed double value
   * @throws NotDoubleException if the string is not a valid number
   * @throws NegativeNumberException if the value is negative
   */
  public static double validateAmount(String amount) {
    if (amount.matches(DOUBLE_PATTERN)) {
      double amountDouble = Double.parseDouble(amount);
      if (amountDouble < 0) {
        throw new NegativeNumberException("Amount cannot be negative");
      }
      return amountDouble;
    } else {
      throw new NotDoubleException("Amount must be a number");
    }
  }

  /**
   * Displays an alert message indicating a validation error.
   *
   * @param e the exception causing the validation error
   */
  public static void wrongInputMessage(Exception e) {
    Alert alert = new Alert(Alert.AlertType.WARNING);
    alert.setTitle("Warning");
    alert.setHeaderText("Illegal input");
    alert.setContentText(e.getMessage());

    DialogPane dialog = alert.getDialogPane();
    dialog.getStylesheets().add(
        ValidateInput.class.getResource("/stylesheet/stylesheet.css").toExternalForm());
    dialog.getStyleClass().add("dialog");

    alert.showAndWait();
  }

  /**
   * Validates and parses a string input to ensure proper capitalization.
   *
   * @param string the string to parse
   * @return the parsed string with the first letter capitalized
   */
  private static String parseString(String string) {
    return string.substring(0, 1).toUpperCase() + string.substring(1).toLowerCase();
  }

  /**
   * Validates a unit string against a predefined list of valid units.
   *
   * @param unit the unit to validate
   * @return the validated unit
   * @throws IllegalUnitException if the unit is not in the list of valid units
   */
  public static String validateUnit(String unit) {
    unit = validateString(unit);
    if (UNITS.contains(unit)) {
      return unit;
    } else {
      throw new IllegalUnitException("Unit is not valid");
    }
  }

  /**
   * Validates if two unit strings are the same.
   *
   * @param inputUnit the unit to check
   * @param existingUnit the existing unit to compare against
   * @return true if the units are the same, false otherwise
   */
  public static boolean validateUnit(String inputUnit, String existingUnit){
    if (inputUnit.equals(existingUnit)) {
      return true;
    } else {
      return false;
    }
  }

  /**
   * Validates a unit conversion and performs conversion if units are different.
   *
   * @param inputUnit the new unit to validate
   * @param existingUnit the existing unit to check against
   * @param amount the original amount
   * @return the converted amount if units are compatible
   * @throws IllegalUnitException if the unit is not valid
   * @throws IllegalUnitConversionException if the conversion is not possible
   */
  public static double validateUnit(String inputUnit, String existingUnit, double amount) {
    if (!UNITS.contains(inputUnit)) {
      throw new IllegalUnitException("Unit is not valid");
    }

    if (!inputUnit.equals(existingUnit)) {
      if (GRAM_UNITS.contains(existingUnit) && KG_UNITS.contains(inputUnit)) {
        amount = convertKgToGram(amount);
      } else if (KG_UNITS.contains(existingUnit) && GRAM_UNITS.contains(inputUnit)){
        amount = convertGramToKg(amount);
      } else if (DL_UNITS.contains(existingUnit) && LITRE_UNITS.contains(inputUnit)){
        amount = convertLitreToDl(amount);
      } else if (LITRE_UNITS.contains(existingUnit) && DL_UNITS.contains(inputUnit)){
        amount = convertDlToLitre(amount);
      } else if (STK_UNITS.contains(existingUnit)) {
        throw new IllegalUnitConversionException("Cannot convert between pieces and other units.");
      } else {
        throw new IllegalUnitConversionException("Units are not compatible. It is not possible to convert between " + existingUnit + " and " + inputUnit + ".");
      }
    }
    return amount;
  }

  /**
   * Converts a given amount from grams to kilograms.
   *
   * @param amount the amount in grams
   * @return the converted amount in kilograms
   */
  private static double convertGramToKg(double amount) {
    return amount / 1000;
  }

  /**
   * Converts a given amount from kilograms to grams.
   *
   * @param amount the amount in kilograms
   * @return the converted amount in grams
   */
  private static double convertKgToGram(double amount) {
    return amount * 1000;
  }

  /**
   * Converts a given amount from litres to decilitres.
   *
   * @param amount the amount in litres
   * @return the converted amount in decilitres
   */
  private static double convertLitreToDl(double amount) {
    return amount * 10;
  }

  /**
   * Converts a given amount from decilitres to litres.
   *
   * @param amount the amount in decilitres
   * @return the converted amount in litres
   */
  private static double convertDlToLitre(double amount) {
    return amount / 10;
  }


}
