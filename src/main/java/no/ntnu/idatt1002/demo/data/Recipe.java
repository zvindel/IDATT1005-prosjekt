package no.ntnu.idatt1002.demo.data;

import no.ntnu.idatt1002.demo.repo.Inventory;
import no.ntnu.idatt1002.demo.repo.RecipeIngredientRegister;
import no.ntnu.idatt1002.demo.repo.ShoppingList;

import java.util.logging.Logger;

/**
 * Represents a Recipe, containing a name, a set of instructions, and a list of ingredients.
 * This class provides methods to manage a recipe and add its ingredients to a
 * shopping list if they are not sufficiently stocked in an inventory.
 */
public class Recipe {


  String recipeName;
  String instructions;
  RecipeIngredientRegister ingredients;
  Logger logger = Logger.getLogger(Recipe.class.getName());

  /**
   * Constructs a new Recipe with a given name, instructions, and a register of ingredients.
   *
   * @param recipeName the name of the recipe
   * @param instructions the instructions for preparing the recipe
   * @param ingredients a register containing the recipe's ingredients
   */
  public Recipe(String recipeName, String instructions, RecipeIngredientRegister ingredients){
    this.recipeName = recipeName;
    this.instructions = instructions;
    this.ingredients = ingredients;
  }

  /**
   * Adds the ingredients to the shopping list if they are not in the inventory or
   * if the quantity is less than the quantity in the shopping list.
   *
   * @param shoppingList the shopping list
   * @param inventory the inventory
   */
  public void addToShoppingList(ShoppingList shoppingList, Inventory inventory) {
    ingredients.getList().values().forEach(ingredient -> {
      if (!inventory.getList().containsKey(ingredient.getName())) {
        shoppingList.addToList(ingredient, ingredient.getQuantityRequired());
      } else if (inventory.getQuantity(ingredient.getName()) < ingredient.getQuantityRequired()) {
        if (shoppingList.getList().containsKey(ingredient.getName())) {
          shoppingList.getItem(ingredient.getName()).addQuantity
                  (ingredient.getQuantityRequired() - inventory.getQuantity(ingredient.getName()));
        } else {
          shoppingList.addToList(ingredient, ingredient.getQuantityRequired() - inventory.getQuantity(ingredient.getName()));
        }
      } else if (inventory.getQuantity(ingredient.getName()) > ingredient.getQuantityRequired()) {
        logger.info("You have enough of " + ingredient.getName() + " in your inventory");
      }
    });
  }

  /**
   * Gets the name of the recipe.
   *
   * @return the name of the recipe
   */
  public String getRecipeName() {
    return recipeName;
  }

  /**
   * Update the recipe name.
   *
   * @param recipeName the new name of the recipe
   */
  public void setRecipeName(String recipeName) {
    this.recipeName = recipeName;
  }

  /**
   * Gets the instructions for preparing the recipe.
   *
   * @return the instructions as a string
   */
  public String getInstructions() {
    return instructions;
  }

  /**
   * Sets new instructions.
   *
   * @param instructions the new instructions
   */
  public void setInstructions(String instructions) {
    this.instructions = instructions;
  }

  /**
   * Gets the register of ingredients for the recipe.
   *
   * @return the register containing the recipe's ingredients
   */
  public RecipeIngredientRegister getIngredients() {
    return this.ingredients;
  }

  /**
   * Provides a simple string representation of the recipe, which is its name.
   *
   * @return the recipe name
   */
  @Override
  public String toString() {
    return recipeName;
  }
}
