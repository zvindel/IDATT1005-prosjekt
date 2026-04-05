package no.ntnu.idatt1002.demo.data.Ingredient;

import javafx.beans.property.BooleanProperty;
import javafx.beans.property.SimpleBooleanProperty;

/**
 * Extends the Ingredient class to manage shopping list specifics such as quantity needed and bought status.
 * This class handles operations specific to managing ingredients in a shopping list,
 * including tracking quantity needed and whether the item has been purchased.
 */
public class ShoppingListIngredient extends Ingredient {

  private double quantityNeeded;
  private BooleanProperty bought; // Boolean property for checkbox
  Ingredient ingredient;

  /**
   * Constructor for creating a new shopping list ingredient with specified ingredient and quantity needed and initial bought status.
   *
   * @param ingredient The base ingredient from which the shopping list ingredient is created.
   * @param quantityNeeded The initial quantity needed of this ingredient.
   */
  public ShoppingListIngredient(Ingredient ingredient, double quantityNeeded) {
    super(ingredient.getName(), ingredient.getCategory(), ingredient.getUnit());
    this.quantityNeeded = quantityNeeded;
    this.ingredient = ingredient;
    this.bought = new SimpleBooleanProperty(false); // Default value is false
    }

  /**
   * Retrieves the ingredient associated with the shopping list ingredient.
   *
   * @return ingredient The ingredient associated with the shopping list ingredient.
   */
  public Ingredient getIngredient() {
    return ingredient;
  }

  /**
   * Retrieves the quantity needed of the ingredient.
   *
   * @return quantity The quantity needed of the ingredient.
   * */
  public double getQuantityNeeded() {
    return quantityNeeded;
  }

  /**
   * Sets new quantity of the ingredient.
   *
   * @param quantity new quantity.
   */
  public void setQuantity(double quantity) {
    this.quantityNeeded = quantity;
  }

  /**
   * Boolean property for checkbox.
   * Provides access to the BooleanProperty that represents whether the ingredient has been purchased.
   *
   * @return boolean property for checkbox
   */
  public final BooleanProperty boughtProperty() {
    return this.bought;
  }


  /**
   * Retrieves the bought status of the ingredient.
   *
   * @return boolean value of the checkbox
   */
  public final boolean isBought() {
    return this.boughtProperty().get();
  }

  /**
   * Sets the bought status of the ingredient.
   *
   * @param bought
   */
  public final void setBought(final boolean bought) {
    this.boughtProperty().set(bought);
  }

  /**
   * Returns a string representation of the shopping list ingredient, including its name, category, unit, and quantity needed.
   *
   * @return string representation of the ingredient
   */
  @Override
  public String toString() {
    return "InventoryIngredient{" +
            "name: " + name +
            ", category: " + category +
            ", unit: " + unit +
            ", quantity: " + quantityNeeded +
            '}';
  }

  /**
   * Adds quantity to the existing quantity of the ingredient in the shopping list.
   *
   * @param quantity The quantity to add to shopping list ingredient
   */
  public void addQuantity(double quantity) {
    this.quantityNeeded += quantity;
  }
}
