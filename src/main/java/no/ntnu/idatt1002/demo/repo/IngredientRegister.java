package no.ntnu.idatt1002.demo.repo;

import no.ntnu.idatt1002.demo.data.Ingredient.Ingredient;

import java.util.HashMap;
import java.util.Map;


/**
 * Represents a register for managing a collection of ingredients. Provides methods to add, remove, retrieve, and check ingredients by name or ID.
 * This class ensures that each ingredient added has a unique name within the register.
 */
public class IngredientRegister {
  protected HashMap<String, Ingredient> ingredientList = new HashMap<>();

  /**
   * Retrieves the current map of ingredients keyed by their names.
   *
   * @return A map of ingredients, with their names as keys.
   */
  public Map<String, Ingredient> getList() {
    return ingredientList;
  }

  /**
   * Adds all ingredients from a provided map to the ingredient register. Only new ingredients (not already present) are added.
   *
   * @param ingredients A map of ingredients to be added to the register.
   * @throws IllegalArgumentException If any ingredient in the input map already exists in the register.
   */
  public void addAll(Map<String,Ingredient> ingredients){
    for (Ingredient ingredient : ingredients.values()) {
      add(ingredient);
    }
  }

  /**
   * Adds a single ingredient to the register if it does not already exist.
   *
   * @param item The ingredient to add to the register.
   * @throws IllegalArgumentException If the ingredient already exists in the register.
   */
  public void add(Ingredient item) {
    String name = item.getName();
    if (!ingredientList.containsKey(name)) {
      ingredientList.put(name, item);
    } else {
      throw new IllegalArgumentException("Ingredient already exists");
    }
  }

  /**
   * Removes an ingredient from the register by its name.
   *
   * @param name The name of the ingredient to remove.
   * @throws IllegalArgumentException If no ingredient with the given name exists in the register.
   */
  public void remove(String name) {
    if (ingredientList.containsKey(name)) {
      ingredientList.remove(name);
    }else {
      throw new IllegalArgumentException("Ingredient does not exist");
    }
    }

  /**
   * Retrieves an ingredient by its name.
   *
   * @param name The name of the ingredient to retrieve.
   * @return The ingredient associated with the given name.
   * @throws IllegalArgumentException If no ingredient with the given name exists in the register.
   */
  public Ingredient getIngredient(String name) {
    if (ingredientList.containsKey(name)) {
      return ingredientList.get(name);
    }else {
      throw new IllegalArgumentException("Ingredient does not exist");
    }
  }

  /**
   * Retrieves an ingredient by its ID.
   *
   * @param id The ID of the ingredient to retrieve.
   * @return The ingredient with the specified ID.
   * @throws IllegalArgumentException If no ingredient with the specified ID exists in the register.
   */
  public Ingredient getById(int id) {
    for (Ingredient ingredient : ingredientList.values()) {
      if (ingredient.getId() == id) {
        return ingredient;
      }
    }
    throw new IllegalArgumentException("Ingredient with ID " + id + " does not exist");
  }

  /**
   * Returns the number of ingredients currently registered.
   *
   * @return The size of the ingredient list.
   */
  public int getSize() {
    return ingredientList.size();
  }

  /**
   * Checks if an ingredient with the specified name exists in the register.
   *
   * @param name The name of the ingredient to check.
   * @return true if the ingredient exists, false otherwise.
   */
  public boolean contains(String name){
    return ingredientList.containsKey(name);
  }

  /**
   * Retrieves all ingredients in the register.
   *
   * @return A map of all registered ingredients, with their names as keys.
   */
  public Map<String, Ingredient> getAll() {
    return ingredientList;
  }
}
