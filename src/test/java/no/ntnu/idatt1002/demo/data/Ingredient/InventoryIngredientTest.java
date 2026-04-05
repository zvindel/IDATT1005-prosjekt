package no.ntnu.idatt1002.demo.data.Ingredient;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class InventoryIngredientTest {

  Ingredient ingredient;
  InventoryIngredient inventoryIngredient;
  @BeforeEach
  void setUp() {
    ingredient = new Ingredient("name", "category", "unit");
    inventoryIngredient = new InventoryIngredient(ingredient, 10);
  }

  @Test
  @DisplayName("Test if the correct amount is subtracted from the quantity")
  void subtractQuantity() {
    inventoryIngredient.subtractQuantity(5);
    assertEquals(5, inventoryIngredient.getQuantity());
  }

  @Test
  @DisplayName("Test if the correct amount is returned")
  void getQuantity() {
    assertEquals(10, inventoryIngredient.getQuantity());
  }

  @Test
  @DisplayName("Test if the correct string is returned")
  void testToString() {
    assertEquals("InventoryIngredient{name: name, category: category, unit: unit, quantity: 10.0}", inventoryIngredient.toString());

  }

  @Test
  @DisplayName("Test if the quantity is set correctly")
  void setQuantity() {
    inventoryIngredient.setQuantity(2);
    assertEquals(2, inventoryIngredient.getQuantity());
  }

  @Test
  @DisplayName("Test if the correct name is returned")
  void getName() {
    assertEquals("name", inventoryIngredient.getName());
  }

  @Test
  @DisplayName("Test if the correct amount is added to the quantity")
  void addQuantity() {
    inventoryIngredient.addQuantity(5);
    assertEquals(15, inventoryIngredient.getQuantity());
  }
}