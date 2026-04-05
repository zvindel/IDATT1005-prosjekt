package no.ntnu.idatt1002.demo.data.Ingredient;

import javafx.beans.property.BooleanProperty;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ShoppingListIngredientTest {
  ShoppingListIngredient shoppingListIngredient;
  Ingredient ingredient;
  @BeforeEach
  void setUp() {
    ingredient = new Ingredient("Egg", "Dairy", "pcs");
    shoppingListIngredient = new ShoppingListIngredient(ingredient, 12);
  }

  @Test
  @DisplayName("Test if the quantity is correct")
  void getQuantity() {
    assertEquals(12, shoppingListIngredient.getQuantityNeeded());
  }

  @Test
  @DisplayName("Test if the ingredient is correct")
  void getIngredient() {
    assertEquals(ingredient, shoppingListIngredient.getIngredient());
  }

  @Test
  @DisplayName("Test if the set quantity is correct")
  void setQuantity() {
    shoppingListIngredient.setQuantity(10);
    assertEquals(10, shoppingListIngredient.getQuantityNeeded());
  }

  @Test
  @DisplayName("Test if the string representation is correct")
  void testToString() {
    assertEquals("InventoryIngredient{name: Egg, category: Dairy, unit: pcs, quantity: 12.0}", shoppingListIngredient.toString());
  }

  @Test
  @DisplayName("Test if the name is correct")
  void getName() {
    assertEquals("Egg", shoppingListIngredient.getName());
  }

  @Test
  @DisplayName("Test boughtProperty() method")
  void boughtProperty() {
    BooleanProperty boughtProperty = shoppingListIngredient.boughtProperty();
    assertNotNull(boughtProperty);
  }

  @Test
  @DisplayName("Test isBought() method")
  void isBought() {
    shoppingListIngredient.setBought(true);
    boolean isBought = shoppingListIngredient.isBought();
    assertTrue(isBought);
  }

  @Test
  @DisplayName("Test setBought() method")
  void setBought() {
    shoppingListIngredient.setBought(true);
    assertTrue(shoppingListIngredient.boughtProperty().get());
  }
}