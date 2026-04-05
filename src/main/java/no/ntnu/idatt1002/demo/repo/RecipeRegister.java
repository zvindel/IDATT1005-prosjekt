package no.ntnu.idatt1002.demo.repo;

import no.ntnu.idatt1002.demo.data.Recipe;

import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import java.util.Random;

/**
 * Manages a register of recipes, allowing for the addition, deletion, and retrieval of recipes by name.
 * Ensures that each recipe name is unique within the register.
 */
public class RecipeRegister {
  private final HashMap<String, Recipe> recipeList = new HashMap<>();
  private static final Random random = new Random();

  /**
   * Provides access to the complete list of recipes in the register.
   *
   * @return A map of recipes keyed by their names.
   */
  public Map<String, Recipe> getList() {
    return recipeList;
  }

  /**
   * Adds a new recipe to the register if it does not already exist by its name.
   *
   * @param recipe The recipe to be added to the register.
   * @throws IllegalArgumentException If a recipe with the same name already exists in the register.
   */
  public void add(Recipe recipe){
    String name = recipe.getRecipeName();
    if (!recipeList.containsKey(name)) {
      recipeList.put(name, recipe);
    }else {
      throw new IllegalArgumentException("Ingredient already exists");
    }
  }


  /**
   * Removes a recipe from the register based on its name.
   *
   * @param name The name of the recipe to be removed.
   */
  public void remove(String name) {
    recipeList.remove(name);
  }

  /**
   * Retrieves a specific recipe from the register by its name.
   *
   * @param name The name of the recipe to retrieve.
   * @return The recipe associated with the specified name, if it exists in the register.
   * @throws IllegalArgumentException If no recipe with the given name exists in the register.
   */
  public Recipe getRecipe(String name) {
    return recipeList.get(name);
  }

  /**
   * Returns the number of recipes currently stored in the register.
   *
   * @return The size of the recipe list.
   */
  public int getSize() {
    return recipeList.size();
  }

  /**
   * Method that returns a random recipe from the register.
   *
   * @return a random recipe from the register
   */
  public Recipe getRandomRecipe() {
    Collection<Recipe> values = recipeList.values();
    if (values.isEmpty()) {
      //System.out.println("No recipes available");  // Debug statement
      return null; // or throw new IllegalStateException("No recipes available.");
    }
    int index = random.nextInt(values.size());
    Recipe randomRecipe = (Recipe) values.toArray()[index];
    //System.out.println("Random Recipe: " + randomRecipe.getRecipeName());  // Debug statement
    return randomRecipe;
  }
}

