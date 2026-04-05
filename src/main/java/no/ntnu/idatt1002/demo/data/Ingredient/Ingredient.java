package no.ntnu.idatt1002.demo.data.Ingredient;

import javafx.scene.control.CheckBox;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import no.ntnu.idatt1002.demo.repo.IngredientRegister;

/**
 * Represents an ingredient. This class provides methods to manage ingredient
 * properties such as name, category, and unit, and to display ingredient information in a GUI component.
 */
public class Ingredient {
  String name;
  String category;
  String unit;
  int id;

  /**
   * Constructor for creating a new ingredient with specified name, category, and unit.
   *
   * @param name of ingredient.
   * @param category of the ingredient.
   * @param unit of the ingredient.
   */
  public Ingredient(String name, String category, String unit){
    this.name = name;
    this.category = category;
    this.unit = unit;
  }

  /**
   * Returns a graphical component representing the ingredient with a checkbox and label.
   *
   * @return HBox containing a label and a checkbox.
   */
  public HBox getHBox() {
    HBox hbox = new HBox();
    hbox.setSpacing(10); // Set spacing between nodes in the HBox

    Label nameLabel = new Label(name);
    CheckBox checkBox = new CheckBox();

    hbox.getChildren().addAll(nameLabel, checkBox);

    return hbox;
  }

  /**
   * Updates the id of the ingredient. The id must be a positive number.
   *
   * @param id the new id for the ingredient.
   * @throws IllegalArgumentException if id is not a positive number.
   */
  public void setId(int id) {
    try {
      if (id <= 0) {
        throw new IllegalArgumentException("Id needs to be a positive number");
      }
      this.id = id;
    } catch (IllegalArgumentException e) {
      throw new IllegalArgumentException("Id is not valid");
    }
  }

  /**
   * Retrieves the id of the ingredient.
   *
   * @return id of ingredient
   */
  public int getId() {
    return id;
  }

  /**
   * Retrieves the unit of the ingredient.
   *
   * @return unit of ingredient
   */
  public String getUnit() {
    return unit;
  }

  /**
   * Retrieves the name of the ingredient.
   *
   * @return name of ingredient
   */
  public String getName() {
    return name;
  }

  /**
   * Sets new category for the ingredient.
   *
   * @param category to update
   */
  public void setCategory(String category) {
    this.category = category;
  }

  /**
   * Sets new name for the ingredient.
   *
   * @param nameInput to update
   */
  public void setName(String nameInput) {
    this.name = nameInput;
  }

  /**
   * Sets new unit for the ingredient.
   *
   * @param unitInput to update
   */
  public void setUnit(String unitInput) {
    this.unit = unitInput;
  }

  /**
   * Retrieves the category of the ingredient.
   *
   * @return category of ingredient
   */
  public String getCategory() {
    return category;
  }

  /**
   * Returns a string representation of the ingredient, including its name, category, and unit.
   *
   * @return string representation of the ingredient
   */
  @Override
  public String toString() {
    return "Ingredient{" +
            "name='" + name + '\'' +
            ", category='" + category + '\'' +
            ", unit='" + unit + '\'' +
            '}';
  }
}
