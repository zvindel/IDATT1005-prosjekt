package no.ntnu.idatt1002.demo.database;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

/**
 * Provides methods to initialize default data in various tables within the database.
 * This includes initializing default ingredients, inventory, shopping list items, recipes, and recipe ingredients.
 */
public class DefaultDataInitializer {

  /**
   * Initializes all default data tables by calling specific initialization methods for each table.
   *
   * @param connection The database connection to use for data initialization.
   * @throws SQLException If an SQL error occurs during initialization.
   */
  public static void initializeDefaultData(Connection connection) throws SQLException {
    initializeDefaultDataIngredient(connection);
    initializeDefaultDataInventory(connection);
    initializeDefaultDataShoppingList(connection);
    initializeDefaultDataRecipes(connection);
    initializeDefaultDataRecipeIngredients(connection);
  }

  static boolean isInitialized = false;

  /**
   * Initializes default data in the IngredientRegister table. Inserts default ingredients if the table is empty.
   *
   * @param connection The database connection to use for data initialization.
   * @throws SQLException If an SQL error occurs during data insertion.
   */
  private static void initializeDefaultDataIngredient(Connection connection) throws SQLException {
    ResultSet rs = connection.createStatement().executeQuery("SELECT COUNT(*) FROM IngredientRegister");
    if (rs.next() && rs.getInt(1) == 0) {
      String insertIngredients = "INSERT INTO IngredientRegister (ingredient_id, name, category, unit) VALUES (?, ?, ?, ?)";
      try (PreparedStatement preparedStatement = connection.prepareStatement(insertIngredients)) {
        preparedStatement.setInt(1, 1);
        preparedStatement.setString(2, "Tomato");
        preparedStatement.setString(3, "Vegetable");
        preparedStatement.setString(4, "Pieces");
        preparedStatement.executeUpdate();

        preparedStatement.setInt(1, 2);
        preparedStatement.setString(2, "Flour");
        preparedStatement.setString(3, "Grain");
        preparedStatement.setString(4, "Kg");
        preparedStatement.executeUpdate();

        preparedStatement.setInt(1, 3);
        preparedStatement.setString(2, "Salt");
        preparedStatement.setString(3, "Spice");
        preparedStatement.setString(4, "Gram");
        preparedStatement.executeUpdate();

        preparedStatement.setInt(1, 4);
        preparedStatement.setString(2, "Bread");
        preparedStatement.setString(3, "Bakery");
        preparedStatement.setString(4, "Pieces");
        preparedStatement.executeUpdate();

        preparedStatement.setInt(1, 5);
        preparedStatement.setString(2, "Bananas");
        preparedStatement.setString(3, "Fruit");
        preparedStatement.setString(4, "Pieces");
        preparedStatement.executeUpdate();

        preparedStatement.setInt(1, 6);
        preparedStatement.setString(2, "Milk");
        preparedStatement.setString(3, "Dairy");
        preparedStatement.setString(4, "L");
        preparedStatement.executeUpdate();

        preparedStatement.setInt(1, 7);
        preparedStatement.setString(2, "Ground beef");
        preparedStatement.setString(3, "Meat");
        preparedStatement.setString(4, "Kg");
        preparedStatement.executeUpdate();

        preparedStatement.setInt(1, 8);
        preparedStatement.setString(2, "Chicken");
        preparedStatement.setString(3, "Meat");
        preparedStatement.setString(4, "Kg");
        preparedStatement.executeUpdate();

        preparedStatement.setInt(1, 9);
        preparedStatement.setString(2, "Egg");
        preparedStatement.setString(3, "Dairy");
        preparedStatement.setString(4, "Pieces");
        preparedStatement.executeUpdate();

        preparedStatement.setInt(1, 10);
        preparedStatement.setString(2, "Pepper");
        preparedStatement.setString(3, "Spice");
        preparedStatement.setString(4, "Gram");
        preparedStatement.executeUpdate();

        preparedStatement.setInt(1, 11);
        preparedStatement.setString(2, "Coconut Milk");
        preparedStatement.setString(3, "Dairy");
        preparedStatement.setString(4, "L");
        preparedStatement.executeUpdate();

        preparedStatement.setInt(1, 12);
        preparedStatement.setString(2, "Curry Paste");
        preparedStatement.setString(3, "Spice");
        preparedStatement.setString(4, "Gram");
        preparedStatement.executeUpdate();

        isInitialized = true;
      }
    }
    rs.close();
  }

  /**
   * Initializes default data in the Inventory table. Inserts default inventory items based on initialization status.
   *
   * @param connection The database connection to use for data initialization.
   * @throws SQLException If an SQL error occurs during data insertion.
   */
  private static void initializeDefaultDataInventory(Connection connection) throws SQLException {
    if (isInitialized) {
      String insertInventory = "INSERT INTO Inventory (ingredient_id, quantity) VALUES (?, ?)";
      try (PreparedStatement preparedStatement = connection.prepareStatement(insertInventory)) {

        preparedStatement.setInt(1, 1);
        preparedStatement.setInt(2, 10);
        preparedStatement.executeUpdate();

        preparedStatement.setInt(1, 2);
        preparedStatement.setInt(2, 5);
        preparedStatement.executeUpdate();

        preparedStatement.setInt(1, 3);
        preparedStatement.setInt(2, 100);
        preparedStatement.executeUpdate();

        preparedStatement.setInt(1, 4);
        preparedStatement.setInt(2, 20);
        preparedStatement.executeUpdate();

        preparedStatement.setInt(1, 5);
        preparedStatement.setInt(2, 15);
        preparedStatement.executeUpdate();

        preparedStatement.setInt(1, 6);
        preparedStatement.setInt(2, 2);
        preparedStatement.executeUpdate();

        preparedStatement.setInt(1, 7);
        preparedStatement.setInt(2, 5);
        preparedStatement.executeUpdate();

        preparedStatement.setInt(1, 8);
        preparedStatement.setInt(2, 3);
        preparedStatement.executeUpdate();

        preparedStatement.setInt(1, 9);
        preparedStatement.setInt(2, 10);
        preparedStatement.executeUpdate();

        preparedStatement.setInt(1, 10);
        preparedStatement.setInt(2, 50);
        preparedStatement.executeUpdate();
      }
    }
  }

  /**
   * Initializes default data in the ShoppingList table. Inserts default shopping list items based on initialization status.
   *
   * @param connection The database connection to use for data initialization.
   * @throws SQLException If an SQL error occurs during data insertion.
   */
  private static void initializeDefaultDataShoppingList(Connection connection) throws SQLException {
    if (isInitialized) {
      String insertShoppingList = "INSERT INTO ShoppingList (ingredient_id, quantity_needed) VALUES (?, ?)";
      try (PreparedStatement preparedStatement = connection.prepareStatement(insertShoppingList)) {
        preparedStatement.setInt(1, 1);
        preparedStatement.setInt(2, 5);
        preparedStatement.executeUpdate();

        preparedStatement.setInt(1, 2);
        preparedStatement.setInt(2, 1);
        preparedStatement.executeUpdate();

        preparedStatement.setInt(1, 3);
        preparedStatement.setInt(2, 30);
        preparedStatement.executeUpdate();

        preparedStatement.setInt(1, 4);
        preparedStatement.setInt(2, 5);
        preparedStatement.executeUpdate();

        preparedStatement.setInt(1, 5);
        preparedStatement.setInt(2, 10);
        preparedStatement.executeUpdate();
      }
    }
  }

  /**
   * Initializes default recipes in the RecipeRegister table. Inserts default recipes based on initialization status.
   *
   * @param connection The database connection to use for data initialization.
   * @throws SQLException If an SQL error occurs during data insertion.
   */
  private static void initializeDefaultDataRecipes(Connection connection) throws SQLException {
    if (isInitialized) {
      String insertRecipes = "INSERT INTO RecipeRegister (recipe_id, title, instructions) VALUES (?, ?, ?)";
      try (PreparedStatement preparedStatement = connection.prepareStatement(insertRecipes)) {
        preparedStatement.setInt(1, 1);
        preparedStatement.setString(2, "Banana bread");
        preparedStatement.setString(3, "Mix flour, sugar, and bananas. Bake in the oven for 30 minutes.");
        preparedStatement.executeUpdate();

        preparedStatement.setInt(1, 2);
        preparedStatement.setString(2, "Tomato soup");
        preparedStatement.setString(3, "Boil tomatoes, add salt and pepper. Serve hot.");
        preparedStatement.executeUpdate();

        preparedStatement.setInt(1, 3);
        preparedStatement.setString(2, "Chicken curry");
        preparedStatement.setString(3, "Fry chicken, add curry paste and coconut milk. Serve with rice.");
        preparedStatement.executeUpdate();
      }
    }
  }

  /**
   * Initializes default recipe ingredients in the RecipeIngredients table. Inserts default recipe ingredients
   * based on initialization status and linked to existing recipes and ingredients.
   *
   * @param connection The database connection to use for data initialization.
   * @throws SQLException If an SQL error occurs during data insertion.
   */
  private static void initializeDefaultDataRecipeIngredients(Connection connection) throws SQLException {
    if (isInitialized) { // if table is empty
      String insertSQL = "INSERT INTO RecipeIngredients (recipe_id, ingredient_id, quantity_required) VALUES (?, ?, ?)";
      String selectSQL = "SELECT recipe_id FROM RecipeRegister WHERE title = ?";
      String ingredientSelectSQL = "SELECT ingredient_id FROM IngredientRegister WHERE name = ?";

      try (PreparedStatement insertStatement = connection.prepareStatement(insertSQL);
           PreparedStatement selectStatement = connection.prepareStatement(selectSQL);
           PreparedStatement ingredientSelectStatement = connection.prepareStatement(ingredientSelectSQL)) {

        selectStatement.setString(1, "Banana bread");
        ResultSet rs = selectStatement.executeQuery();
        if (rs.next()) {
          int recipeId = rs.getInt(1);
          ingredientSelectStatement.setString(1, "Bananas");
          ResultSet ingredientRs = ingredientSelectStatement.executeQuery();
          if (ingredientRs.next()) {
            int ingredientId = ingredientRs.getInt(1);
            insertStatement.setInt(1, recipeId);
            insertStatement.setInt(2, ingredientId);
            insertStatement.setInt(3, 3);
            insertStatement.executeUpdate();
          }
          ingredientSelectStatement.setString(1, "Flour");
          ingredientRs = ingredientSelectStatement.executeQuery();
          if (ingredientRs.next()) {
            int ingredientId = ingredientRs.getInt(1);
            insertStatement.setInt(1, recipeId);
            insertStatement.setInt(2, ingredientId);
            insertStatement.setInt(3, 250);
            insertStatement.executeUpdate();
          }
        }

        selectStatement.setString(1, "Tomato soup");
        rs = selectStatement.executeQuery();
        if (rs.next()) {
          int recipeId = rs.getInt(1);
          ingredientSelectStatement.setString(1, "Tomato");
          ResultSet ingredientRs = ingredientSelectStatement.executeQuery();
          if (ingredientRs.next()) {
            int ingredientId = ingredientRs.getInt(1);
            insertStatement.setInt(1, recipeId);
            insertStatement.setInt(2, ingredientId);
            insertStatement.setInt(3, 8);
            insertStatement.executeUpdate();
          }
          ingredientSelectStatement.setString(1, "Salt");
          ingredientRs = ingredientSelectStatement.executeQuery();
          if (ingredientRs.next()) {
            int ingredientId = ingredientRs.getInt(1);
            insertStatement.setInt(1, recipeId);
            insertStatement.setInt(2, ingredientId);
            insertStatement.setInt(3, 2);
            insertStatement.executeUpdate();
          }
        }

        selectStatement.setString(1, "Chicken curry");
        rs = selectStatement.executeQuery();
        if (rs.next()) {
          int recipeId = rs.getInt(1);
          ingredientSelectStatement.setString(1, "Chicken");
          ResultSet ingredientRs = ingredientSelectStatement.executeQuery();
          if (ingredientRs.next()) {
            int ingredientId = ingredientRs.getInt(1);
            insertStatement.setInt(1, recipeId);
            insertStatement.setInt(2, ingredientId);
            insertStatement.setInt(3, 500);
            insertStatement.executeUpdate();
          }
          ingredientSelectStatement.setString(1, "Curry Paste");
          ingredientRs = ingredientSelectStatement.executeQuery();
          if (ingredientRs.next()) {
            int ingredientId = ingredientRs.getInt(1);
            insertStatement.setInt(1, recipeId);
            insertStatement.setInt(2, ingredientId);
            insertStatement.setInt(3, 50);
            insertStatement.executeUpdate();
          }
          ingredientSelectStatement.setString(1, "Coconut Milk");
          ingredientRs = ingredientSelectStatement.executeQuery();
          if (ingredientRs.next()) {
            int ingredientId = ingredientRs.getInt(1);
            insertStatement.setInt(1, recipeId);
            insertStatement.setInt(2, ingredientId);
            insertStatement.setInt(3, 250);
            insertStatement.executeUpdate();
          }
        }
      }
    }
  }
}
