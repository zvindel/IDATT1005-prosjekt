package no.ntnu.idatt1002.demo.data.Ingredient;

/**
 * Extends the Ingredient class to manage inventory specifics such as quantity.
 * This class represents an inventory item that includes an ingredient and its associated quantity.
 */
public class InventoryIngredient extends Ingredient{
  private double quantity;
  Ingredient ingredient;

  /**
   * Creates a new ingredient.
   *
   * @param ingredient of the inventory ingredient
   * @param quantity of the ingredient
   */
  public InventoryIngredient(Ingredient ingredient, double quantity) {
    super(ingredient.getName(), ingredient.getCategory(), ingredient.getUnit());
    this.quantity = quantity;
    this.ingredient = ingredient;
  }

    /**
     * Retrieves the ingredient associated with the inventory ingredient.
     *
     * @return ingredient
     */
  public Ingredient getIngredient() {
    return ingredient;
  }

  /**
   * Method that subtracts an amount from the quantity of the ingredient
   *
   * @param amount to subtract
   */
  public void subtractQuantity(double amount) {
    this.quantity -= amount;
  }

  /**
   * Retrieves the quantity of the ingredient
   *
   * @return quantity of ingredient
   * */
  public double getQuantity() {
    return quantity;
  }

  /**
   * Sets the quantity of the ingredient
   *
   * @param quantity to set
   */
  public void setQuantity(double quantity) {
    this.quantity = quantity;
  }

  /**
   * Returns a string representation of the inventory ingredient, including its name, category, unit, and quantity.
   *
   * @return A string describing the inventory ingredient.
   */
  @Override
  public String toString() {
    return "InventoryIngredient{" +
            "name: " + name +
            ", category: " + category +
            ", unit: " + unit +
            ", quantity: " + quantity +
            '}';
  }

  /**
   * Adds quantity to the existing quantity of the ingredient.
   *
   * @param quantity The amount to add to the ingredient's current quantity.
   */
  public void addQuantity(double quantity) {
    this.quantity += quantity;
  }
}
