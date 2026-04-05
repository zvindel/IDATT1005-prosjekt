package no.ntnu.idatt1002.demo.repo;

import no.ntnu.idatt1002.demo.data.Ingredient.RecipeIngredient;

import java.util.HashMap;
import java.util.Map;

/**
 * Manages a register of recipe ingredients, enabling addition of ingredients, and the ability to check
 * and manage ingredient quantities against an inventory.
 * This register ensures unique naming for each ingredient.
 */
public class RecipeIngredientRegister {

  private final HashMap<String, RecipeIngredient> ingredientList = new HashMap<>();

  /**
   * Adds a recipe ingredient to the register if it does not already exist by its name.
   *
   * @param item The recipe ingredient to be added.
   * @throws IllegalArgumentException If an ingredient with the same name already exists in the register.
   */
  public void add(RecipeIngredient item) {
    if (!ingredientList.containsKey(item.getName())) {
      ingredientList.put(item.getName(), item);
    } else {
      throw new IllegalArgumentException("Ingredient already exists");
    }
  }

  /**
   * Subtracts the required quantity of a named ingredient from the inventory, based on its usage in a recipe.
   * Throws an exception if the ingredient is not in the inventory or if there is insufficient quantity.
   *
   * @param inventory The inventory from which the ingredient quantity will be subtracted.
   * @param name The name of the ingredient to subtract from the inventory.
   * @throws IllegalArgumentException If the ingredient is not in the inventory or if the inventory has insufficient quantity.
   */
  public void subtractFromInventory(Inventory inventory, String name) throws IllegalArgumentException{
    if (inventory.getList().containsKey(name)) {
      RecipeIngredient ingredientInRecipe = this.ingredientList.get(name);
      if (inventory.getQuantity(name) >= ingredientInRecipe.getQuantityRequired()) {
        inventory.subtractQuantity(ingredientInRecipe.getQuantityRequired(), name);
      } else {
        throw new IllegalArgumentException("Not enough of the ingredient in inventory");
      }
    }else {
      throw new IllegalArgumentException("Ingredient not in inventory");
    }
  }

  /**
   * Retrieves a recipe ingredient by name from the register.
   *
   * @param name The name of the recipe ingredient to retrieve.
   * @return The recipe ingredient if it exists in the register.
   * @throws IllegalArgumentException If no ingredient with the given name exists in the register.
   */
  public RecipeIngredient getRecipeIngredient(String name) {
    return ingredientList.get(name);
  }

  /**
   * Provides access to the complete list of recipe ingredients in the register.
   *
   * @return A map of recipe ingredients keyed by their names.
   */
  public Map<String, RecipeIngredient> getList() {
    return ingredientList;
  }

}
