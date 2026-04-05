package no.ntnu.idatt1002.demo.repo;

import no.ntnu.idatt1002.demo.data.Ingredient.Ingredient;
import no.ntnu.idatt1002.demo.data.Ingredient.RecipeIngredient;
import no.ntnu.idatt1002.demo.data.Recipe;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class RecipeRegisterTest {
  RecipeRegister recipeRegister;
  Recipe pancakes;
  Recipe omelette;
  RecipeIngredient egg;

  @BeforeEach
  void setUp() {
    recipeRegister = new RecipeRegister();
    egg = new RecipeIngredient(
            new Ingredient("Egg", "Protein", "Piece"), 3);
    RecipeIngredient milk = new RecipeIngredient(
            new Ingredient("Milk", "Dairy", "Litre"), 1);
    RecipeIngredient flour = new RecipeIngredient(
            new Ingredient("flour", "grain", "kg"), 0.2);

    RecipeIngredientRegister pancakeIngredients = new RecipeIngredientRegister();
    pancakeIngredients.add(egg);
    pancakeIngredients.add(milk);
    pancakeIngredients.add(flour);

    RecipeIngredientRegister omeletteIngredients = new RecipeIngredientRegister();
    omeletteIngredients.add(egg);
    omeletteIngredients.add(milk);

    pancakes = new Recipe("Pancakes", "Mix all ingredients together and fry in a pan",
            pancakeIngredients);
    omelette = new Recipe("Omelette", "Mix all ingredients together", omeletteIngredients);

    recipeRegister.add(pancakes);
    recipeRegister.add(omelette);
  }

  @Test
  @DisplayName("Check if the correct list is returned")
  void getList() {
    assertEquals(2, recipeRegister.getSize());
    assertEquals(pancakes, recipeRegister.getList().get("Pancakes"));
    assertEquals(omelette, recipeRegister.getList().get("Omelette"));
  }

  @Test
  @DisplayName("Check if the recipe is added")
  void add() {
    RecipeIngredient bacon = new RecipeIngredient(
            new Ingredient("Bacon", "Meat", "Piece"), 2);
    RecipeIngredientRegister eggBaconIngredients = new RecipeIngredientRegister();
    eggBaconIngredients.add(bacon);
    eggBaconIngredients.add(egg);
    Recipe baconAndEgg = new Recipe("Bacon and Egg", "Fry bacon and egg together", eggBaconIngredients);
    recipeRegister.add(baconAndEgg);
    assertEquals(3, recipeRegister.getSize());
    assertEquals(baconAndEgg, recipeRegister.getList().get("Bacon and Egg"));

    IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> {
      recipeRegister.add(pancakes);
    });
    assertEquals("Ingredient already exists", exception.getMessage());
  }

  @Test
  @DisplayName("Check if the recipe is removed")
  void remove() {
    recipeRegister.remove("Pancakes");
    assertEquals(1, recipeRegister.getSize());
    assertEquals(omelette, recipeRegister.getList().get("Omelette"));
    assertNull(recipeRegister.getList().get("Pancakes"));
  }

  @Test
  void getRecipe() {
    assertEquals(pancakes, recipeRegister.getRecipe("Pancakes"));
    assertEquals(omelette, recipeRegister.getRecipe("Omelette"));
  }

  @Test
  void getSize() {
    assertEquals(2, recipeRegister.getSize());
  }
}