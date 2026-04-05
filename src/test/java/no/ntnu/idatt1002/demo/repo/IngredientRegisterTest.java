package no.ntnu.idatt1002.demo.repo;

import no.ntnu.idatt1002.demo.data.Ingredient.Ingredient;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.HashMap;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

class IngredientRegisterTest {

  IngredientRegister ingredientRegister = new IngredientRegister();
  Ingredient milk;
  Ingredient flour;
  Ingredient egg;
  @BeforeEach
  void setUp() {
    milk = new Ingredient("milk", "dairy", "litre");
    flour = new Ingredient("flour", "grain", "kg");
    egg = new Ingredient("egg", "dairy", "pcs");
    ingredientRegister.add(milk);
    ingredientRegister.add(flour);
    ingredientRegister.add(egg);
  }

  @Test
  @DisplayName("Test if the list is returned correctly")
  void getList() {
    assertEquals(3, ingredientRegister.getList().size());
  }

  @Test
  @DisplayName("Test if the ingredients are added to the list")
  void addAll() {
    Ingredient sugar = new Ingredient("sugar", "grain", "kg");
    Ingredient salt = new Ingredient("salt", "grain", "kg");
    Ingredient pepper = new Ingredient("pepper", "grain", "kg");
    HashMap<String, Ingredient> ingredientList2 = new HashMap<>();
    ingredientList2.put(sugar.getName(), sugar);
    ingredientList2.put(salt.getName(), salt);
    ingredientList2.put(pepper.getName(), pepper);
    ingredientRegister.addAll(ingredientList2);
    assertEquals(6, ingredientRegister.getList().size());
  }

  @Test
  @DisplayName("Test if the ingredient is added to the list")
  void add() {
    Ingredient sugar = new Ingredient("sugar", "grain", "kg");
    ingredientRegister.add(sugar);
    assertEquals(4, ingredientRegister.getList().size());
    assertEquals(sugar, ingredientRegister.getList().get("sugar"));

    IllegalArgumentException exception
        = assertThrows(IllegalArgumentException.class, () -> {
      ingredientRegister.add(milk);});
    assertEquals("Ingredient already exists", exception.getMessage());
  }

  @Test
  @DisplayName("Test if the ingredient is removed from the list")
  void remove() {
    ingredientRegister.remove("milk");
    assertEquals(2, ingredientRegister.getList().size());
    assertNull(ingredientRegister.getList().get("milk"));

    IllegalArgumentException exception
        = assertThrows(IllegalArgumentException.class, () -> {
      ingredientRegister.remove("test");});
    assertEquals("Ingredient does not exist", exception.getMessage());
  }

  @Test
  @DisplayName("Test if the ingredient is returned")
  void getIngredient() {
    assertEquals("milk", ingredientRegister.getIngredient("milk").getName());
    IllegalArgumentException exception
        = assertThrows(IllegalArgumentException.class, () -> {
      ingredientRegister.getIngredient("test");});
    assertEquals("Ingredient does not exist", exception.getMessage());
  }

  @Test
  @DisplayName("Test if true is returned when the ingredient is in the list")
  void contains() {
    assertTrue(ingredientRegister.contains("milk"));
  }

  @Test
  void getById_ExistingIngredient() {
    milk.setId(1);
    int idToSearch = milk.getId();
    Ingredient foundIngredient = ingredientRegister.getById(idToSearch);
    assertEquals(milk, foundIngredient);
  }

  @Test
  void getById_NonExistingIngredient() {
    int nonExistingId = 999;

    IllegalArgumentException exception
        = assertThrows(IllegalArgumentException.class, () -> {
      ingredientRegister.getById(nonExistingId);
    });
    assertEquals("Ingredient with ID " + nonExistingId
        + " does not exist", exception.getMessage());
  }

  @Test
  void testGetSize() {
    assertEquals(3, ingredientRegister.getSize());
    ingredientRegister.add(new Ingredient("Eple", "Frukt", "stk"));
    assertEquals(4, ingredientRegister.getSize());
  }

  @Test
  void testGetAll_EmptyList() {
    ingredientRegister.remove("milk");
    ingredientRegister.remove("flour");
    ingredientRegister.remove("egg");
    Map<String, Ingredient> allIngredients = ingredientRegister.getAll();
    assertTrue(allIngredients.isEmpty());
  }

  @Test
  void testGetAll_NonEmptyList() {
    Map<String, Ingredient> allIngredients = ingredientRegister.getAll();
    assertTrue(allIngredients.containsKey("milk"));
    assertTrue(allIngredients.containsKey("flour"));
    assertTrue(allIngredients.containsKey("egg"));
    assertEquals(milk, allIngredients.get("milk"));
    assertEquals(flour, allIngredients.get("flour"));
    assertEquals(egg, allIngredients.get("egg"));
  }
}