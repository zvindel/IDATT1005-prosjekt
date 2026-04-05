package no.ntnu.idatt1002.demo.repo;

import no.ntnu.idatt1002.demo.data.Ingredient.Ingredient;
import no.ntnu.idatt1002.demo.data.Ingredient.ShoppingListIngredient;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ShoppingListTest {
  ShoppingList shoppingList;

  ShoppingListIngredient milk = new ShoppingListIngredient(new Ingredient("milk", "dairy", "litre"),1);

   ShoppingListIngredient flour = new ShoppingListIngredient(new Ingredient("flour", "grain", "kg"),1);

   ShoppingListIngredient egg = new ShoppingListIngredient(new Ingredient("egg", "dairy", "pcs"),1);

  @BeforeEach
  void setUp() {
    shoppingList = new ShoppingList();
    shoppingList.addToList(milk);
    shoppingList.addToList(flour);
    shoppingList.addToList(egg);
  }
  @Test
  @DisplayName("Test if the ShoppingListIngredient is added to the shopping list")
  void addShoppingIngredientToList() {
    ShoppingListIngredient sugar = new ShoppingListIngredient(new Ingredient("sugar", "grain", "kg"),1);
    shoppingList.addToList(sugar);
    assertEquals(4, shoppingList.getList().size());
  }

  @Test
  @DisplayName("Test if the ingredient is added to the shopping list")
  void addToList() {
    shoppingList.addToList(new Ingredient("sugar", "grain", "kg"), 1);
    assertEquals(4, shoppingList.getList().size());
  }

  @Test
  @DisplayName("Test if the ingredient is removed from the shopping list")
  void removeFromList() {
    shoppingList.removeFromList("milk");
    assertEquals(2, shoppingList.getList().size());
  }

  @Test
  @DisplayName("Test if the correct list is returned")
  void getList() {
    assertEquals(3, shoppingList.getList().size());

    assertEquals("milk", shoppingList.getList().get("milk").getName());
    assertEquals("flour", shoppingList.getList().get("flour").getName());
    assertEquals("egg", shoppingList.getList().get("egg").getName());
  }

  @Test
  @DisplayName("Test if the correct size is returned")
  void getSize() {
    assertEquals(3, shoppingList.getSize());
  }

  @Test
  @DisplayName("Test if the correct item is returned")
  void getItem(){
    assertEquals(milk, shoppingList.getItem("milk"));
    assertEquals(flour, shoppingList.getItem("flour"));
    assertEquals(egg, shoppingList.getItem("egg"));
  }

  @Test
  @DisplayName("Test if the correct quantity is returned")
  void getQuantity() {
    assertEquals(1, shoppingList.getQuantity("milk"));
    assertEquals(1, shoppingList.getQuantity("flour"));
    assertEquals(1, shoppingList.getQuantity("egg"));
  }
}