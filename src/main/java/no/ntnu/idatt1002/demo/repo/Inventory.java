package no.ntnu.idatt1002.demo.repo;

import no.ntnu.idatt1002.demo.data.Ingredient.Ingredient;
import no.ntnu.idatt1002.demo.data.Ingredient.InventoryIngredient;
import no.ntnu.idatt1002.demo.data.Ingredient.ShoppingListIngredient;

import java.util.HashMap;
import java.util.Map;


/**
 * Represents the user's inventory of ingredients, allowing for operations such as adding, deleting,
 * and querying ingredients based on their names.
 * This class manages ingredients and ensures each is uniquely
 * identified within the inventory.
 */
public class Inventory{

  private final HashMap<String, InventoryIngredient> ingredientList = new HashMap<>();

  /**
   * Adds a new ingredient to the inventory if it does not already exist.
   *
   * @param ingredient The ingredient to be added to the inventory.
   * @throws IllegalArgumentException If the ingredient already exists in the inventory.
   */
  public void addToInventory(InventoryIngredient ingredient){
    if (!ingredientList.containsKey(ingredient.getName())) {
      ingredientList.put(ingredient.getName(), ingredient);
    } else {
      throw new IllegalArgumentException("Ingredient already exists in inventory");
    }
  }

  /**
   * Deletes an ingredient from the inventory based on its object reference.
   *
   * @param ingredientToDelete The ingredient to be deleted.
   */
  public void deleteFromInventory(InventoryIngredient ingredientToDelete){
    ingredientList.remove(ingredientToDelete.getName());
  }

  /**
   * Retrieves the quantity of a specific ingredient in the inventory.
   *
   * @param ingredient The ingredient for which the quantity is required.
   * @return The quantity of the specified ingredient.
   */
  public double getQuantity(InventoryIngredient ingredient){
    return ingredientList.get(ingredient.getName()).getQuantity();
  }

  /**
   * Retrieves the quantity of a specific ingredient in the inventory by its name.
   *
   * @param name The name of the ingredient.
   * @return The quantity of the specified ingredient.
   */
  public double getQuantity(String name) {
    return getIngredient(name).getQuantity();
  }

  /**
   * Converts items from a shopping list into inventory ingredients, adding or updating quantities as necessary.
   *
   * @param item The shopping list ingredient to add to inventory.
   * @param ingredientRegister The register containing available ingredients to ensure consistency in the inventory.
   */
  public void addFromShoppingList(ShoppingListIngredient item, IngredientRegister ingredientRegister) {
    String name = item.getName();
    double quantity = item.getQuantityNeeded();
    Ingredient ingredient;
    if (ingredientRegister.contains(name)) {
      ingredient = ingredientRegister.getIngredient(name);
    } else {
      ingredient = new Ingredient(name, item.getCategory(), item.getUnit());
      ingredientRegister.add(ingredient);
    }

    if (!ingredientList.containsKey(name)) {
      ingredientList.put(name, new InventoryIngredient(ingredient, quantity));
    }else {
      ingredientList.get(name).addQuantity(quantity);
    }
  }

  /**
   * Provides access to the entire list of inventory ingredients.
   *
   * @return The complete map of inventory ingredients, keyed by ingredient names.
   */
  public Map<String, InventoryIngredient> getList() {
    return ingredientList;
  }

  /**
   * Retrieves an inventory ingredient by its name.
   *
   * @param name The name of the ingredient to retrieve.
   * @return The inventory ingredient associated with the specified name.
   * @throws IllegalArgumentException If the ingredient does not exist in the inventory.
   */
  public InventoryIngredient getIngredient(String name){
    if (ingredientList.containsKey(name)) {
      return ingredientList.get(name);
    } else {
      throw new IllegalArgumentException("Ingredient does not exist in inventory");
    }

  }

  /**
   * Returns the number of ingredients in the inventory.
   *
   * @return The size of the inventory.
   */
  public int getSize() {
    return ingredientList.size();
  }

  /**
   * Checks if an ingredient is present in the inventory by its name.
   *
   * @param name The name of the ingredient to search for.
   * @return true if the ingredient exists in the inventory, false otherwise.
   */
  public boolean searchInventory(String name) {
    return ingredientList.containsKey(name);
  }

  /**
   * Subtracts a specified amount from the quantity of an ingredient in the inventory.
   *
   * @param amountToSubtract The amount to subtract from the ingredient's quantity.
   * @param name The name of the ingredient from which to subtract the quantity.
   */
  public void subtractQuantity(double amountToSubtract, String name) {
    getIngredient(name).subtractQuantity(amountToSubtract);
  }

  /**
   * Retrieves the ingredient object from the inventory
   *
   * @param name of the ingredient
   * @return the ingredient object
   */
  public Ingredient getIngredientObject(String name) {
    return getIngredient(name).getIngredient();
  }
}

