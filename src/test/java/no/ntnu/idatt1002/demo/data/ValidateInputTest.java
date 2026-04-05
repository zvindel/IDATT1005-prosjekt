package no.ntnu.idatt1002.demo.data;

import no.ntnu.idatt1002.demo.data.exceptions.*;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ValidateInputTest {

  @Test
  void validateString() {
    String input = "Valid String";
    String expected = "Valid string";
    assertEquals(expected, ValidateInput.validateString(input));
  }
  @Test
  void validateInvalidString(){
    String input = "123";
    assertThrows(IllegalStringException.class, () -> {
      ValidateInput.validateString(input);
    });
  }

  @Test
  void validatePositiveAmount() {
    String amount = "10";
    double expected = 10.0;
    assertEquals(expected, ValidateInput.validateAmount(amount));
  }
  @Test
  void validateNotDoubleAmount() {
    String amount = "abc";
    assertThrows(NotDoubleException.class, () -> {
      ValidateInput.validateAmount(amount);
    });
  }
  @Test
  void validateUnit() {
    String unit = "Gram";
    assertEquals(unit, ValidateInput.validateUnit(unit));
  }

  @Test
  void testInvalidUnit() {
    String unit = "invalid";
    assertThrows(IllegalUnitException.class, () -> {
      ValidateInput.validateUnit(unit);
    });
  }

  @Test
  void testSameUnit() {
    String inputUnit = "Gram";
    String existingUnit = "Gram";
    assertTrue(ValidateInput.validateUnit(inputUnit, existingUnit));
  }
  @Test
  void testDifferentUnit() {
    String inputUnit = "Kg";
    String existingUnit = "Gram";
    assertFalse(ValidateInput.validateUnit(inputUnit, existingUnit));
  }

  @Test
  void validateUnitConversions(){
    String inputUnit = "Gram";
    String existingUnit = "Kg";
    double amount = 1000;
    double expected = 1.0;
    assertEquals(expected, ValidateInput.validateUnit(inputUnit, existingUnit, amount));
  }
  @Test
  void validateInvalidUnitConversions(){
    String inputUnit = "Kg";
    String existingUnit = "Litre";
    double amount = 1000;
    assertThrows(IllegalUnitConversionException.class, () -> {
      ValidateInput.validateUnit(inputUnit, existingUnit, amount);
    });
  }

}