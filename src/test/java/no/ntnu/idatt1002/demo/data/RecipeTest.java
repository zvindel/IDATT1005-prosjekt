package no.ntnu.idatt1002.demo.data;

import no.ntnu.idatt1002.demo.data.Ingredient.Ingredient;
import no.ntnu.idatt1002.demo.data.Ingredient.InventoryIngredient;
import no.ntnu.idatt1002.demo.data.Ingredient.RecipeIngredient;
import no.ntnu.idatt1002.demo.repo.Inventory;
import no.ntnu.idatt1002.demo.repo.RecipeIngredientRegister;
import no.ntnu.idatt1002.demo.repo.ShoppingList;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

import static org.junit.jupiter.api.Assertions.*;

class RecipeTest {
  Recipe recipe;
  RecipeIngredientRegister ingredients;

  @BeforeEach
  void setUp() {
    ingredients = new RecipeIngredientRegister();
    ingredients.add(new RecipeIngredient(new Ingredient("milk", "dairy", "dl"), 5));
    ingredients.add(new RecipeIngredient(new Ingredient("flour", "grain", "kg"), 0.5));
    ingredients.add(new RecipeIngredient(new Ingredient("egg", "dairy", "pcs"), 5));

    recipe = new Recipe("Pancakes", "Mix the ingredients and fry them", ingredients);
  }

  @Test
  @DisplayName("Test if the ingredients are added to the shopping list or added to the inventory")
  void addToShoppingList() {
    ShoppingList shoppingList = new ShoppingList();
    shoppingList.addToList(new Ingredient("milk", "dairy", "dl"), 5);

    Inventory inventory = new Inventory();
    Ingredient egg = ingredients.getList().get("egg").getIngredient();
    inventory.addToInventory(new InventoryIngredient(egg, 2));

    recipe.addToShoppingList(shoppingList, inventory);

    //test if the correct amount of ingredients are added to the shopping list
    assertEquals(3, shoppingList.getList().size());

    //test if the correct quantity of an ingredient already in the inventory is added to the shopping list
    assertEquals(3, shoppingList.getItem("egg").getQuantityNeeded());

    //test if the correct quantity of an ingredient not in the inventory is added to the shopping list
    assertEquals(5, shoppingList.getItem("milk").getQuantityNeeded());

    //test if a message is printed if the quantity of an ingredient in the inventory is greater than the quantity in the recipe
    ByteArrayOutputStream outputStreamCaptor = new ByteArrayOutputStream();
    System.setOut(new PrintStream(outputStreamCaptor));

    Ingredient flour = ingredients.getList().get("flour").getIngredient();
    inventory.addToInventory(new InventoryIngredient(flour, 1));
    recipe.addToShoppingList(shoppingList, inventory);

    //assertTrue(outputStreamCaptor.toString().trim().contains("You have enough of flour in your inventory"));

    // Reset System.out
    System.setOut(System.out);
  }

  @Test
  @DisplayName("Test if the recipe name is returned")
  void getRecipeName() {
    assertEquals("Pancakes", recipe.getRecipeName());
  }

  @Test
  @DisplayName("Test if the recipe name is updated")
  void setRecipeName() {
    recipe.setRecipeName("Waffles");
    assertEquals("Waffles", recipe.getRecipeName());
  }

  @Test
  @DisplayName("Test if the instructions are returned")
  void getInstructions() {
    assertEquals("Mix the ingredients and fry them", recipe.getInstructions());
  }

  @Test
  @DisplayName("Test if the instructions are updated")
  void setInstructions() {
    recipe.setInstructions("Mix the ingredients and bake them");
    assertEquals("Mix the ingredients and bake them", recipe.getInstructions());
  }

  @Test
  @DisplayName("Test if the ingredients are returned")
  void getIngredients() {
    assertEquals(ingredients, recipe.getIngredients());
  }
}