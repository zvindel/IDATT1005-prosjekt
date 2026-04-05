package no.ntnu.idatt1002.demo.data.Ingredient;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class RecipeIngredientTest {
  Ingredient ingredient;
  RecipeIngredient recipeIngredient;
  @BeforeEach
  void setUp() {
    ingredient = new Ingredient("Egg", "Protein", "Piece");
    recipeIngredient = new RecipeIngredient(ingredient, 2);
  }

  @Test
  @DisplayName("Check if the correct quantity is returned")
  void getQuantity() {
    assertEquals(2, recipeIngredient.getQuantityRequired());
  }

  @Test
  @DisplayName("Check if the correct quantity is set")
  void setQuantity() {
    recipeIngredient.setQuantity(3);
    assertEquals(3, recipeIngredient.getQuantityRequired());
  }

  @Test
  @DisplayName("Check if the correct string representation is returned")
  void testToString() {
    assertEquals("InventoryIngredient{name: Egg, category: Protein, unit: Piece, quantity Required: 2.0}", recipeIngredient.toString());
  }

  @Test
  void getName() {
    assertEquals("Egg", recipeIngredient.getName());
  }
}