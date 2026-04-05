package no.ntnu.idatt1002.demo.database;

import no.ntnu.idatt1002.demo.data.Ingredient.Ingredient;
import no.ntnu.idatt1002.demo.data.Ingredient.InventoryIngredient;
import no.ntnu.idatt1002.demo.data.Ingredient.RecipeIngredient;
import no.ntnu.idatt1002.demo.data.Ingredient.ShoppingListIngredient;
import no.ntnu.idatt1002.demo.data.Recipe;
import no.ntnu.idatt1002.demo.repo.*;

import java.sql.*;
import java.util.Map;

/**
 * Handles database operations for loading and pushing data related to recipes,
 * ingredients, inventory, and shopping lists.
 * This class manages interactions with a SQL-based database,
 * ensuring that in-memory data is consistent with the database.
 */
public class DBOperations {
  public static final IngredientRegister ingredientRegister = new IngredientRegister();
  public static final RecipeRegister recipeRegister = new RecipeRegister();
  public static final Inventory inventory = new Inventory();
  public static final ShoppingList shoppingList = new ShoppingList();

  /**
   * Loads data from the database into in-memory structures such as ingredient registers,
   * recipe registers, inventory, and shopping lists.
   * This method connects to the database and fetches all relevant information to populate
   * the data structures used by the application.
   *
   * @throws SQLException if there is an error accessing the database
   */
  public static void loadDataToHashMaps() throws SQLException {
    try (Connection connection = DBConnectionProvider.getConnection()) {

      loadIngredients(connection, ingredientRegister);
      loadRecipes(connection, recipeRegister, ingredientRegister);
      loadInventory(connection, inventory, ingredientRegister);
      loadShoppingList(connection, shoppingList, ingredientRegister);
    }
  }

  /**
   * Pushes in-memory data back to the database, overwriting existing data.
   * This method clears existing tables and inserts new data based on current application state.
   *
   * @throws SQLException if there is an error accessing the database
   */
  public static void pushDataToDatabase() throws SQLException {
    try (Connection connection = DBConnectionProvider.getConnection()) {
      clearTables(connection);

      insertIngredients(connection, ingredientRegister);
      insertRecipes(connection, recipeRegister);

      for (Recipe recipe : recipeRegister.getList().values()) {
        insertRecipeIngredients(connection, recipe);
      }

      insertInventory(connection, inventory);
      insertShoppingList(connection, shoppingList, ingredientRegister);
    }
  }

  /**
   * Loads all ingredients from the database into the ingredient register.
   *
   * @param connection the database connection to use
   * @param ingredientRegister the register to store the loaded ingredients
   * @throws SQLException if there is an error during the SQL operation
   */
  private static void loadIngredients(Connection connection, IngredientRegister ingredientRegister) throws SQLException {
    String sql = "SELECT * FROM IngredientRegister";
    try (PreparedStatement preparedStatement = connection.prepareStatement(sql)) {
      try (ResultSet resultSet = preparedStatement.executeQuery()) {
        while (resultSet.next()) {
          int ingredientId = resultSet.getInt("ingredient_id");
          String name = resultSet.getString("name");
          String category = resultSet.getString("category");
          String unit = resultSet.getString("unit");

          System.out.println("Loaded ingredient: ID=" + ingredientId + ", Name=" + name + ", Category=" + category + ", Unit=" + unit);

          Ingredient ingredient = new Ingredient(name, category, unit);
          ingredient.setId(ingredientId);
          ingredientRegister.add(ingredient);
        }
      }
    }
  }

  /**
   * Loads all recipes from the database into the recipe register.
   *
   * @param connection the database connection to use
   * @param recipeRegister the register to store the loaded recipes
   * @param ingredientRegister the register containing the base ingredients
   * @throws SQLException if there is an error during the SQL operation
   */
  private static void loadRecipes(Connection connection, RecipeRegister recipeRegister, IngredientRegister ingredientRegister) throws SQLException {
    String recipeSql = "SELECT r.title, r.instructions, i.ingredient_id, i.quantity_required " +
            "FROM RecipeRegister r " +
            "INNER JOIN RecipeIngredients i ON r.recipe_id = i.recipe_id " +
            "ORDER BY r.title";
    try (PreparedStatement recipeStatement = connection.prepareStatement(recipeSql)) {
      try (ResultSet recipeResultSet = recipeStatement.executeQuery()) {
        String currentTitle = null;
        String instructions = null;
        RecipeIngredientRegister currentRecipeIngredientRegister = null;

        while (recipeResultSet.next()) {
          String title = recipeResultSet.getString("title");
          String newInstructions = recipeResultSet.getString("instructions");

          if (!title.equals(currentTitle)) {
            if (currentTitle != null) {
              Recipe recipe = new Recipe(currentTitle, instructions, currentRecipeIngredientRegister);
              recipeRegister.add(recipe);
            }

            currentTitle = title;
            instructions = newInstructions;

            currentRecipeIngredientRegister = new RecipeIngredientRegister();
          }

          int ingredientId = recipeResultSet.getInt("ingredient_id");
          int quantityRequired = recipeResultSet.getInt("quantity_required");
          Ingredient ingredient = ingredientRegister.getById(ingredientId);
          currentRecipeIngredientRegister.add(new RecipeIngredient(ingredient, quantityRequired));
        }

        if (currentTitle != null) {
          Recipe recipe = new Recipe(currentTitle, instructions, currentRecipeIngredientRegister);
          recipeRegister.add(recipe);
        }
      }
    }
  }

  /**
   * Loads the current inventory from the database.
   *
   * @param connection the database connection to use
   * @param ingredientList the inventory to store the loaded data
   * @param ingredientRegister the register containing the ingredients
   * @throws SQLException if there is an error during the SQL operation
   */
  private static void loadInventory(Connection connection, Inventory ingredientList, IngredientRegister ingredientRegister) throws SQLException {
    String sql = "SELECT * FROM Inventory";
    try (PreparedStatement preparedStatement = connection.prepareStatement(sql)) {
      try (ResultSet resultSet = preparedStatement.executeQuery()) {
        while (resultSet.next()) {
          int ingredientId = resultSet.getInt("ingredient_id");
          int quantity = resultSet.getInt("quantity");
          Ingredient ingredient = ingredientRegister.getById(ingredientId);
          ingredientList.addToInventory(new InventoryIngredient(ingredient, quantity));
        }
      }
    }
  }

  /**
   * Loads the shopping list from the database.
   *
   * @param connection the database connection to use
   * @param shoppingList the shopping list to store the loaded data
   * @param ingredientRegister the register containing the ingredients
   * @throws SQLException if there is an error during the SQL operation
   */
  private static void loadShoppingList(Connection connection, ShoppingList shoppingList, IngredientRegister ingredientRegister) throws SQLException {
    String sql = "SELECT ingredient_id, quantity_needed FROM ShoppingList";
    try (PreparedStatement preparedStatement = connection.prepareStatement(sql)) {
      try (ResultSet resultSet = preparedStatement.executeQuery()) {
        while (resultSet.next()) {
          int ingredientId = resultSet.getInt("ingredient_id");
          int quantityNeeded = resultSet.getInt("quantity_needed");
          Ingredient ingredient = ingredientRegister.getById(ingredientId);
          shoppingList.addToList(new ShoppingListIngredient(ingredient, quantityNeeded));
        }
      }
    }
  }

  /**
   * Clears all data from specified tables in the database.
   *
   * @param connection the database connection to use
   * @throws SQLException if there is an error during the SQL operation
   */
  private static void clearTables(Connection connection) throws SQLException {
    clearTable(connection, "IngredientRegister");
    clearTable(connection, "RecipeRegister");
    clearTable(connection, "Inventory");
    clearTable(connection, "RecipeIngredients");
    clearTable(connection, "ShoppingList");
  }

  /**
   * Clears a specific table in the database.
   *
   * @param connection the database connection to use
   * @param tableName the name of the table to clear
   * @throws SQLException if there is an error during the SQL operation
   */
  private static void clearTable(Connection connection, String tableName) throws SQLException {
    String sql = "DELETE FROM " + tableName;
    try (PreparedStatement preparedStatement = connection.prepareStatement(sql)) {
      preparedStatement.executeUpdate();
    }
  }

  /**
   * Inserts all ingredients from the ingredient register into the database.
   *
   * @param connection the database connection to use
   * @param ingredientRegister the register containing the ingredients
   * @throws SQLException if there is an error during the SQL operation
   */
  private static void insertIngredients(Connection connection, IngredientRegister ingredientRegister) throws SQLException {
    String sql = "INSERT INTO IngredientRegister (ingredient_id, name, category, unit) VALUES ( ?, ?, ?, ?)";
    try (PreparedStatement preparedStatement = connection.prepareStatement(sql)) {
      int ingredientId = 1;
      for (Map.Entry<String, Ingredient> entry : ingredientRegister.getAll().entrySet()) {
        Ingredient ingredient = entry.getValue();
        preparedStatement.setInt(1, ingredientId++);
        preparedStatement.setString(2, ingredient.getName());
        preparedStatement.setString(3, ingredient.getCategory());
        preparedStatement.setString(4, ingredient.getUnit());
        preparedStatement.addBatch();
      }
      preparedStatement.executeBatch();
    }
  }

  /**
   * Inserts all recipes from the recipe register into the database.
   *
   * @param connection the database connection to use
   * @param recipeRegister the register containing the recipes
   * @throws SQLException if there is an error during the SQL operation
   */
  private static void insertRecipes(Connection connection, RecipeRegister recipeRegister) throws SQLException {
    String sql = "INSERT INTO RecipeRegister (title, instructions) VALUES (?, ?)";
    try (PreparedStatement preparedStatement = connection.prepareStatement(sql)) {
      for (Map.Entry<String, Recipe> entry : recipeRegister.getList().entrySet()) {
        Recipe recipe = entry.getValue();
        preparedStatement.setString(1, recipe.getRecipeName());
        preparedStatement.setString(2, recipe.getInstructions());
        preparedStatement.addBatch();
      }
      preparedStatement.executeBatch();
    }
  }

  /**
   * Inserts the current inventory into the database.
   *
   * @param connection the database connection to use
   * @param inventory the inventory to insert
   * @throws SQLException if there is an error during the SQL operation
   */
  private static void insertInventory(Connection connection, Inventory inventory) throws SQLException {
    String insertSql = "INSERT INTO Inventory (ingredient_id, quantity) VALUES (?, ?)";
    String selectSql = "SELECT ingredient_id FROM IngredientRegister WHERE name = ?";
    try (PreparedStatement insertStatement = connection.prepareStatement(insertSql);
         PreparedStatement selectStatement = connection.prepareStatement(selectSql)) {
      for (Map.Entry<String, InventoryIngredient> entry : inventory.getList().entrySet()) {
        InventoryIngredient inventoryIngredient = entry.getValue();
        String ingredientName = entry.getKey();
        selectStatement.setString(1, ingredientName);
        try (ResultSet resultSet = selectStatement.executeQuery()) {
          if (resultSet.next()) {
            int ingredientId = resultSet.getInt("ingredient_id");
            insertStatement.setInt(1, ingredientId);
            insertStatement.setDouble(2, inventoryIngredient.getQuantity());
            insertStatement.addBatch();
          }
        }
      }
      insertStatement.executeBatch();
    }
  }

  /**
   * Inserts all ingredients for a given recipe into the database.
   *
   * @param connection the database connection to use
   * @param recipe the recipe whose ingredients are to be inserted
   * @throws SQLException if there is an error during the SQL operation
   */
  private static void insertRecipeIngredients(Connection connection, Recipe recipe) throws SQLException {
    String insertSql = "INSERT INTO RecipeIngredients (recipe_id, ingredient_id, quantity_required) VALUES (?, ?, ?)";
    String selectSql = "SELECT recipe_id FROM RecipeRegister WHERE title = ?";
    String ingredientSelectSql = "SELECT ingredient_id FROM IngredientRegister WHERE name = ?";

    try (PreparedStatement insertStatement = connection.prepareStatement(insertSql);
         PreparedStatement selectStatement = connection.prepareStatement(selectSql);
         PreparedStatement ingredientSelectStatement = connection.prepareStatement(ingredientSelectSql)) {

      selectStatement.setString(1, recipe.getRecipeName());

      try (ResultSet resultSet = selectStatement.executeQuery()) {
        if (resultSet.next()) {
          int recipeId = resultSet.getInt("recipe_id");

          for (RecipeIngredient recipeIngredient : recipe.getIngredients().getList().values()) {
            String ingredientName = recipeIngredient.getIngredient().getName();

            ingredientSelectStatement.setString(1, ingredientName);

            try (ResultSet ingredientResultSet = ingredientSelectStatement.executeQuery()) {
              if (ingredientResultSet.next()) {
                int ingredientId = ingredientResultSet.getInt("ingredient_id");
                insertStatement.setInt(1, recipeId);
                insertStatement.setInt(2, ingredientId);
                insertStatement.setDouble(3, recipeIngredient.getQuantityRequired());
                insertStatement.addBatch();
              }
            }
          }
        }
      }

      insertStatement.executeBatch();
    }
  }

  /**
   * Inserts the current shopping list into the database.
   *
   * @param connection the database connection to use
   * @param shoppingList the shopping list to insert
   * @param ingredientRegister the register containing the ingredients
   * @throws SQLException if there is an error during the SQL operation
   */
  private static void insertShoppingList(Connection connection, ShoppingList shoppingList, IngredientRegister ingredientRegister) throws SQLException {
    String insertSql = "INSERT INTO ShoppingList (ingredient_id, quantity_needed) VALUES (?, ?)";
    String selectSql = "SELECT ingredient_id FROM IngredientRegister WHERE name = ?";
    try (PreparedStatement insertStatement = connection.prepareStatement(insertSql);
         PreparedStatement selectStatement = connection.prepareStatement(selectSql)) {
      for (Map.Entry<String, ShoppingListIngredient> entry : shoppingList.getList().entrySet()) {
        ShoppingListIngredient shoppingListIngredient = entry.getValue();
        String ingredientName = entry.getKey();
        if (ingredientRegister.contains(ingredientName)) {
          selectStatement.setString(1, ingredientName);
          try (ResultSet resultSet = selectStatement.executeQuery()) {
            if (resultSet.next()) {
              int ingredientId = resultSet.getInt("ingredient_id");
              insertStatement.setInt(1, ingredientId);
              insertStatement.setDouble(2, shoppingListIngredient.getQuantityNeeded());
              insertStatement.addBatch();
            }
          }
        }
      }
      insertStatement.executeBatch();
    }
  }
}