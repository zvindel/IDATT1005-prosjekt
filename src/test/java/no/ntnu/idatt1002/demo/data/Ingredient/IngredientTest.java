package no.ntnu.idatt1002.demo.data.Ingredient;

import javafx.scene.control.CheckBox;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class IngredientTest {
  Ingredient ingredient;
  @BeforeEach
  void setUp() {
   ingredient = new Ingredient("name", "category", "unit");
  }

  @Test
  @DisplayName("Test that the id that is returned is correct")
  void getId() {
    ingredient.setId(5);
    assertEquals(5, ingredient.getId());
  }

  @Test
  @DisplayName("Test if the id is set to a negative number, it should throw an exception")
  void setIdNegative() {
    assertThrows(IllegalArgumentException.class, ()-> ingredient.setId(-1));
  }

  @Test
  @DisplayName("Test that the returned unit is correct")
  void getUnit() {
    assertEquals("unit", ingredient.getUnit());
  }

  @Test
  @DisplayName("Test that the returned name is correct")
  void getName() {
    assertEquals("name", ingredient.getName());
  }

  @Test
  @DisplayName("Test that the category is set correctly")
  void setCategory() {
    ingredient.setCategory("newCategory");
    assertEquals("newCategory", ingredient.getCategory());
  }

  @Test
  @DisplayName("Test that the name is set correctly")
  void setName() {
    ingredient.setName("newName");
    assertEquals("newName", ingredient.getName());
  }

  @Test
  @DisplayName("Test that the unit is set correctly")
  void setUnit() {
    ingredient.setUnit("newUnit");
    assertEquals("newUnit", ingredient.getUnit());
  }

  @Test
  @DisplayName("Test that the category is returned correctly")
  void getCategory() {
    assertEquals("category", ingredient.getCategory());
  }

  @Test
  @DisplayName("Test that the correct tostring is returned")
  void testToString() {
    assertEquals("Ingredient{name='name', category='category', unit='unit'}", ingredient.toString());
  }
}