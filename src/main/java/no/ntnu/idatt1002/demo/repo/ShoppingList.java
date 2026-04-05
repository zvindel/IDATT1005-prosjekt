package no.ntnu.idatt1002.demo.repo;

import no.ntnu.idatt1002.demo.data.Ingredient.Ingredient;
import no.ntnu.idatt1002.demo.data.Ingredient.RecipeIngredient;
import no.ntnu.idatt1002.demo.data.Ingredient.ShoppingListIngredient;
import no.ntnu.idatt1002.demo.database.DBOperations;

import java.util.HashMap;
import java.util.Map;

/**
 * Manages a shopping list, allowing the addition and removal of shopping list ingredients.
 * This class provides methods to manage individual items by name and keeps track of their quantities.
 */
public class ShoppingList {

  private final Map<String, ShoppingListIngredient> items = new HashMap<>();

  /**
   * Adds an ingredient to the shopping list with a specified quantity. If the ingredient is already present,
   * it will not replace the existing entry.
   *
   * @param item The ingredient to add to the shopping list.
   * @param quantity The quantity of the ingredient needed.
   */
  public void addToList(Ingredient item, double quantity) {
    String name = item.getName();
    items.putIfAbsent(name, new ShoppingListIngredient(item, quantity));
  }

  /**
   * Adds a fully defined shopping list ingredient to the list. If the item is already present,
   * it will not replace the existing entry.
   *
   * @param item The shopping list ingredient to add.
   */
  public void addToList(ShoppingListIngredient item) {
    String name = item.getName();
    items.putIfAbsent(name, item);
  }

  /**
   * Removes an item from the shopping list by its name.
   *
   * @param name The name of the item to be removed.
   */
  public void removeFromList(String name) {
    items.remove(name);
  }

  /**
   * Retrieves the current list of items on the shopping list.
   *
   * @return A map of shopping list items, keyed by item names.
   */
  public Map<String, ShoppingListIngredient> getList() {
    return items;
  }

  /**
   * Returns the number of items currently in the shopping list.
   *
   * @return The size of the shopping list.
   */
  public int getSize() {
    return items.size();
  }

  /**
   * Retrieves a specific shopping list item by name.
   *
   * @param name The name of the item to retrieve.
   * @return The shopping list ingredient if it exists, otherwise null.
   */
  public ShoppingListIngredient getItem(String name) {
    if(items.containsKey(name))
      return items.get(name);
    else
      throw new IllegalArgumentException("Item not found in shopping list");
  }

  /**
   * Gets the quantity needed of a specific item in the shopping list by its name.
   *
   * @param name The name of the item.
   * @return The quantity needed for the specified item.
   */
  public double getQuantity(String name) {
    return items.get(name).getQuantityNeeded();
  }

  /**
   * Provides a string representation of the entire shopping list, listing all items and their quantities.
   *
   * @return A formatted string of all items in the shopping list.
   */
  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("Shopping List:\n");
    for (ShoppingListIngredient item : items.values()) {
      sb.append(item).append("\n");
    }
    return sb.toString();
  }

  /**
   * Adds a recipe ingredient to the shopping list, creating or updating it if necessary.
   * If the ingredient is not in the ingredient register, it's added there.
   *
   * @param item the recipe ingredient to add
   * @param ingredientRegister the register containing all known ingredients
   */
  public void addFromRecipe(RecipeIngredient item, IngredientRegister ingredientRegister) {
    String name = item.getName();
    double quantity = item.getQuantityRequired();
    Ingredient ingredient;
    if (ingredientRegister.contains(name)) {
      ingredient = ingredientRegister.getIngredient(name);
    } else {
      ingredient = new Ingredient(name, item.getCategory(), item.getUnit());
      ingredientRegister.add(ingredient);
    }

    if (!items.containsKey(name)) {
      items.put(name, new ShoppingListIngredient(ingredient, quantity));
    } else {
      items.get(name).addQuantity(quantity);
    }
  }

  /**
   * Adds a recipe ingredient to the shopping list, taking into account existing inventory.
   * If the item exists in inventory, the required quantity is adjusted to account for what is already in stock.
   *
   * @param item the recipe ingredient to add
   * @param inventory the current inventory to check for existing quantities
   */
  public void addFromRecipeIfInInventory(RecipeIngredient item, Inventory inventory) {
    String name = item.getName();
    double quantity = item.getQuantityRequired() - inventory.getQuantity(name);

    if (!items.containsKey(name)) {
      items.put(name, new ShoppingListIngredient(item, quantity));
    } else {
      items.get(name).addQuantity(quantity);
    }
  }

}