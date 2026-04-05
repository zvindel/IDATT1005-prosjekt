package no.ntnu.idatt1002.demo.repo;

import no.ntnu.idatt1002.demo.data.Ingredient.Ingredient;
import no.ntnu.idatt1002.demo.data.Ingredient.InventoryIngredient;
import no.ntnu.idatt1002.demo.data.Ingredient.RecipeIngredient;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class RecipeIngredientRegisterTest {

  RecipeIngredientRegister recipeIngredientRegister;
  Ingredient flourIngredient;
  Ingredient eggIngredient;
  RecipeIngredient flour;
  RecipeIngredient egg;

  @BeforeEach
  void setUp() {
    recipeIngredientRegister = new RecipeIngredientRegister();
    flourIngredient = new Ingredient("flour", "grain", "kg");
    eggIngredient = new Ingredient("egg", "dairy", "pcs");
    flour = new RecipeIngredient(flourIngredient, 2);
    recipeIngredientRegister.add(flour);
    egg = new RecipeIngredient(
            eggIngredient, 5);
    recipeIngredientRegister.add(egg);
  }

  @Test
  @DisplayName("Test if the ingredient is added to the inventory")
  void add() {
    RecipeIngredient ingredient = new RecipeIngredient(
            new Ingredient("milk", "dairy", "litre"), 2);
    recipeIngredientRegister.add(ingredient);
    assertEquals(3, recipeIngredientRegister.getList().size());
    assertEquals(2, recipeIngredientRegister.getRecipeIngredient("milk").getQuantityRequired());
    assertEquals(ingredient, recipeIngredientRegister.getRecipeIngredient("milk"));
    IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> {
      recipeIngredientRegister.add(ingredient);
    });
    assertEquals("Ingredient already exists", exception.getMessage());
  }

  @Test
  @DisplayName("Test if the right amount is subtracted from the inventory")
  void subtractFromInventory() {
    Inventory inventory = new Inventory();
    InventoryIngredient flour = new InventoryIngredient(
            flourIngredient, 3);
    inventory.addToInventory(flour);
    InventoryIngredient egg = new InventoryIngredient(
            eggIngredient, 12);
    inventory.addToInventory(egg);

    recipeIngredientRegister.subtractFromInventory(inventory, "flour");
    assertEquals(1, inventory.getQuantity("flour"));
  }

  @Test
  @DisplayName("Test if the right ingredient is returned")
  void getRecipeIngredient() {
    assertEquals(flour, recipeIngredientRegister.getRecipeIngredient("flour"));
    assertEquals(egg, recipeIngredientRegister.getRecipeIngredient("egg"));
  }

  @Test
  @DisplayName("Test if the right List is returned")
  void getList() {
    assertEquals(2, recipeIngredientRegister.getList().size());
    assertEquals(flour, recipeIngredientRegister.getList().get("flour"));
    assertEquals(egg, recipeIngredientRegister.getList().get("egg"));
  }
}