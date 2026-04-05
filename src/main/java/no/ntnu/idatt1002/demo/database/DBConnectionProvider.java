package no.ntnu.idatt1002.demo.database;

import java.sql.*;

/**
 * A class responsible for creating a sql-lite database.
 */
public class DBConnectionProvider {
  private static final String databaseURL = "jdbc:sqlite::resource:foodplanner";

  /**
   * Method that creates a database if it does not exist.
   * The method creates tables for IngredientRegister, RecipeRegister, Inventory, RecipeIngredients and ShoppingList.
   *
   * @throws SQLException if creating the database fails
   */
  public static void createDB() throws SQLException {

    try {
      Class.forName("org.sqlite.JDBC");
    } catch (ClassNotFoundException e) {
      throw new SQLException("SQLite JDBC driver not found", e);
    }



    try (Connection connection = DriverManager.getConnection(databaseURL)) {

      //Sql-statements for creating tables
      String createIngredientRegisterTable =
              "CREATE TABLE IF NOT EXISTS IngredientRegister " +
                      "(ingredient_id INTEGER PRIMARY KEY , " +
                      "name VARCHAR(255), " +
                      "category VARCHAR(255), " +
                      "unit VARCHAR(255));";
      String createRecipeRegisterTable =
              "CREATE TABLE IF NOT EXISTS RecipeRegister (recipe_id INTEGER PRIMARY KEY, " +
                      "title VARCHAR(255), instructions TEXT);";
      String createInventoryTable =
              "CREATE TABLE IF NOT EXISTS Inventory (ingredient_id INTEGER PRIMARY KEY REFERENCES " +
                      "IngredientRegister(ingredient_id), quantity INTEGER)";
      String createRecipeIngredientsTable =
              "CREATE TABLE IF NOT EXISTS RecipeIngredients (recipe_ingredients_id INTEGER PRIMARY KEY, " +
                      "recipe_id INTEGER REFERENCES RecipeRegister (recipe_id), " +
                      "ingredient_id INTEGER REFERENCES IngredientRegister(ingredient_id), quantity_required INTEGER);";
      String createShoppingListTable =
              "CREATE TABLE IF NOT EXISTS ShoppingList (ingredient_id INTEGER PRIMARY KEY REFERENCES " +
                      "IngredientRegister (ingredient_id), quantity_needed INTEGER);";

      executeStatement(connection, createIngredientRegisterTable);
      executeStatement(connection, createRecipeRegisterTable);
      executeStatement(connection, createInventoryTable);
      executeStatement(connection, createRecipeIngredientsTable);
      executeStatement(connection, createShoppingListTable);


      DefaultDataInitializer.initializeDefaultData(connection);

    } catch (SQLException e) {
      throw new SQLException("Error creating tables: " + e.getMessage(), e);
    }
  }


  /**
   * Method that executes a sql statement.
   *
   * @param connection connection to the database
   * @param sql the sql statement to execute
   * @throws SQLException if executing the statement fails
   */
  private static void executeStatement(Connection connection, String sql) throws SQLException {
    try (PreparedStatement preparedStatement = connection.prepareStatement(sql)) {
      preparedStatement.executeUpdate();
    } catch (SQLException e) {
      throw new SQLException("Error executing statement: " + e.getMessage(), e);
    }
  }

  /**
   * Method that returns a connection to the database.
   *
   * @return connection to the database
   * @throws SQLException if connection to the database fails
   */
  public static Connection getConnection() throws SQLException {
    return DriverManager.getConnection(databaseURL);
  }
}