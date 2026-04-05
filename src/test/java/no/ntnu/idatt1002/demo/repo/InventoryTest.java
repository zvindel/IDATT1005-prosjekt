package no.ntnu.idatt1002.demo.repo;

import no.ntnu.idatt1002.demo.data.Ingredient.Ingredient;
import no.ntnu.idatt1002.demo.data.Ingredient.InventoryIngredient;
import no.ntnu.idatt1002.demo.data.Ingredient.ShoppingListIngredient;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class InventoryTest {

  Inventory inventory;
  InventoryIngredient flour;
  Ingredient milk;
  ShoppingListIngredient shoppingListItem;
  @BeforeEach
  void setUp() {
    inventory = new Inventory();
    flour = new InventoryIngredient(
            new Ingredient("flour", "grain", "kg"),2);
    inventory.addToInventory(flour);
    InventoryIngredient egg = new InventoryIngredient(
            new Ingredient("egg", "dairy", "pcs"),5);
    inventory.addToInventory(egg);

    milk = new Ingredient("milk", "dairy", "litre");
    shoppingListItem = new ShoppingListIngredient(milk,2);
  }

  @Test
  @DisplayName("Test if the ingredient is added to the inventory")
  void addToInventory() {
    InventoryIngredient ingredient = new InventoryIngredient(
            new Ingredient("milk", "dairy", "litre"),2);
    inventory.addToInventory(ingredient);
    assertEquals(3, inventory.getSize());
    assertEquals(2, inventory.getQuantity(ingredient));
    assertEquals(ingredient, inventory.getIngredient("milk"));

    IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> {
      inventory.addToInventory(ingredient);
    });
    assertEquals("Ingredient already exists in inventory", exception.getMessage());
  }

  @Test
  @DisplayName("Test if the ingredient is deleted from the inventory")
  void deleteFromInventory() {
    inventory.deleteFromInventory(inventory.getIngredient("flour"));
    assertEquals(1, inventory.getSize());
    assertFalse(inventory.getList().containsKey("flour"));
  }

  @Test
  @DisplayName("Test if the quantity of an ingredient is returned when an object is passed in")
  void getQuantityFromObject() {
    assertEquals(2, inventory.getQuantity(inventory.getIngredient("flour")));
  }

  @Test
  @DisplayName("Test if an ingredient from the shopping list is added to inventory")
  void addFromShoppingList() {
    IngredientRegister ingredientRegister = new IngredientRegister();
    ingredientRegister.add(milk);
    inventory.addFromShoppingList(shoppingListItem, ingredientRegister);

    assertEquals(3, inventory.getSize());
    assertEquals(2, inventory.getQuantity(inventory.getIngredient("milk")));
    assertEquals(milk, inventory.getIngredient("milk").getIngredient());
  }

  @Test
  @DisplayName("Test if the list of ingredients is returned")
  void getList() {
    assertEquals(2, inventory.getList().size());
    assertEquals(inventory.getIngredient("flour"), inventory.getList().get("flour"));
    assertEquals(inventory.getIngredient("egg"), inventory.getList().get("egg"));
  }

  @Test
  @DisplayName("Test if the ingredient is returned")
  void getIngredient() {
    InventoryIngredient milk = new InventoryIngredient(
            new Ingredient("milk", "dairy", "litre"),2);
    inventory.addToInventory(milk);
    assertEquals(milk, inventory.getIngredient("milk"));
  }

  @Test
  void getIngredient_NonExistingIngredient() {
    IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> {
      inventory.getIngredient("NonExistingIngredientName");
    });
    assertEquals("Ingredient does not exist in inventory", exception.getMessage());
  }

  @Test
  void getSize() {
    assertEquals(2, inventory.getSize());
  }

  @Test
  @DisplayName("Test if the ingredient is searched for in the inventory")
  void searchInventory() {
    assertTrue(inventory.searchInventory("flour"));
  }

  @Test
  @DisplayName("Test if the quantity of an ingredient is updated")
  void subtractQuantity() {
    inventory.subtractQuantity(1, "flour");
    assertEquals(1, inventory.getQuantity("flour"));
  }

  @Test
  @DisplayName("Test if the quantity of an ingredient is returned when a string is passed in")
  void testGetQuantityFromString() {
    assertEquals(2, inventory.getQuantity("flour"));
    assertEquals(5, inventory.getQuantity("egg"));
  }

  @Test
  @DisplayName("Test if the ingredient object is returned")
  void testGetIngredientObject() {
    Ingredient flour = inventory.getIngredientObject("flour");
    assertEquals("flour", flour.getName());
  }
}