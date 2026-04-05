package no.ntnu.idatt1002.demo.data.Ingredient;

/**
 * Represents an ingredient used in a recipe, along with the quantity required.
 * This class extends the Ingredient class, adding a reference to the base ingredient and the required quantity.
 */
public class RecipeIngredient extends Ingredient{

  private double quantityRequired;
  Ingredient ingredient;

  /**
   * Constructs a new RecipeIngredient with a given ingredient and quantity required.
   *
   * @param ingredient the ingredient used in the recipe
   * @param quantityRequired the quantity of the ingredient required for the recipe
   */
  public RecipeIngredient(Ingredient ingredient, double quantityRequired) {
    super(ingredient.getName(), ingredient.getCategory(), ingredient.getUnit());
    this.ingredient = ingredient;
    this.quantityRequired = quantityRequired;
  }

  /**
   * Gets the base ingredient used in this recipe.
   *
   * @return the ingredient used in this recipe
   */
  public Ingredient getIngredient() {
    return ingredient;
  }

  /**
   * Gets the quantity of the ingredient required for the recipe.
   *
   * @return the quantity of the ingredient required
   */
  public double getQuantityRequired() {
    return quantityRequired;
  }

  /**
   * Sets a new quantity for the ingredient required in the recipe.
   *
   * @param quantity the new required quantity
   */
  public void setQuantity(double quantity) {
    this.quantityRequired = quantity;
  }

  /**
   * Provides a string representation of the RecipeIngredient, including its name, category, unit, and required quantity.
   *
   * @return a string describing the RecipeIngredient
   */
  @Override
  public String toString() {
    return "InventoryIngredient{" +
            "name: " + name +
            ", category: " + category +
            ", unit: " + unit +
            ", quantity Required: " + quantityRequired +
            '}';
  }
}
