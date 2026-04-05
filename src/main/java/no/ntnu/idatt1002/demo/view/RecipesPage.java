package no.ntnu.idatt1002.demo.view;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import no.ntnu.idatt1002.demo.data.Recipe;
import no.ntnu.idatt1002.demo.database.DBOperations;
import no.ntnu.idatt1002.demo.repo.RecipeRegister;

/**
 * Represents the recipes page in the Food Planner Application.
 * This class contains the layout and functionality for displaying, adding, and viewing recipes.
 */
public class RecipesPage {

  /**
   * The main container for the recipe page content.
   */
  protected static VBox recipePage = new VBox();

  /**
   * The table view for displaying recipes.
   */
  protected static TableView<Recipe> table;

  /**
   * Private constructor to prevent instantiation.
   */
  private RecipesPage() {

  }

  /**
   * Creates and returns the VBox layout for the recipes page.
   * This method sets up the header, table, and action buttons for managing recipes.
   *
   * @return The VBox layout representing the recipes page.
   */
  public static VBox recipesPage() {
    HBox headerHBox = new HBox();
    headerHBox.getStyleClass().add("rounded-top-corners");
    headerHBox.getStyleClass().add("header-box");

    Label label = new Label("Recipes");
    label.getStyleClass().add("header-label");
    headerHBox.getChildren().add(label);

    headerHBox.setAlignment(Pos.CENTER);
    label.setAlignment(Pos.CENTER);

    TableColumn<Recipe, String> nameColumn = new TableColumn<>("Dish");
    nameColumn.setMinWidth(1000);
    nameColumn.setCellValueFactory(new PropertyValueFactory<>("recipeName"));

    table = new TableView<>();
    table.getStyleClass().add("rounded-bottom-corners");
    table.getStyleClass().add("table-view");
    table.setEditable(true);
    table.setItems(getRecipes());
    table.getColumns().addAll(nameColumn);

    table.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);

    // Buttons
    Button addButton = new Button("Add Recipe");
    addButton.getStyleClass().add("clickable-box-large");
    addButton.setOnAction(e -> addButtonClicked());

    Button seeRecipeButton = new Button("See Recipe");
    seeRecipeButton.getStyleClass().add("clickable-box-large");
    seeRecipeButton.setOnAction(e -> seeRecipeButtonClicked());

    HBox buttonHBox = new HBox();
    buttonHBox.getChildren().addAll(addButton, seeRecipeButton);
    buttonHBox.setPadding(new Insets(10,10,10,0));
    buttonHBox.setSpacing(13);

    recipePage.getChildren().addAll(headerHBox, table, buttonHBox);
    recipePage.setPadding(new Insets(10,10,10,10));

    return recipePage;
  }

  /**
   * Handles the action when the "Add Recipe" button is clicked.
   * This method displays the page for adding a new recipe and hides other recipe-related pages.
   */
  public static void addButtonClicked() {
    if (!MyWindow.recipesWindow.getChildren().contains(AddRecipePage.addRecipePage)) {
      MyWindow.recipesWindow.getChildren().add(AddRecipePage.getAddRecipePage());
    } else {
      AddRecipePage.clearAddRecipePage();
    }

    recipePage.setVisible(false);
    AddRecipePage.addRecipePage.setVisible(true);
    EditRecipePage.editRecipePage.setVisible(false);
    SeeRecipePage.seeRecipePageVbox.setVisible(false);
  }

  /**
   * Handles the action when the "See Recipe" button is clicked.
   * This method displays the page for viewing the selected recipe.
   */
  public static void seeRecipeButtonClicked () {
    ObservableList<Recipe> recipeObservableList = table.getSelectionModel().getSelectedItems();
    Recipe selectedRecipe = recipeObservableList.get(recipeObservableList.size() - 1);

    if (!MyWindow.recipesWindow.getChildren().contains(SeeRecipePage.seeRecipePageVbox)) {
      MyWindow.recipesWindow.getChildren().add(SeeRecipePage.getSeeRecipePage(selectedRecipe));
    } else {
      SeeRecipePage.updateRecipePage(selectedRecipe);
    }

    recipePage.setVisible(false);
    SeeRecipePage.seeRecipePageVbox.setVisible(true);
    AddRecipePage.addRecipePage.setVisible(false);
    EditRecipePage.editRecipePage.setVisible(false);

  }

  /**
   * Sets the visibility of the recipe page to true and hides other recipe-related pages.
   */
  public static void setRecipePage(){
    recipePage.setVisible(true);
    SeeRecipePage.seeRecipePageVbox.setVisible(false);
    AddRecipePage.addRecipePage.setVisible(false);
    EditRecipePage.editRecipePage.setVisible(false);
  }

  /**
   * Retrieves the list of recipes from the database.
   * This method fetches the recipes from the RecipeRegister and returns them as an ObservableList.
   *
   * @return An ObservableList containing the recipes.
   */
  public static ObservableList<Recipe> getRecipes() {
    ObservableList<Recipe> recipes = FXCollections.observableArrayList();

    RecipeRegister recipeRegister = DBOperations.recipeRegister;

    recipes.addAll(recipeRegister.getList().values());

    return recipes;
  }

  /**
   * Adds a new recipe to the recipe table.
   * This method appends a given recipe to the table view's list of items.
   *
   * @param recipe The recipe to add to the table.
   */
  public static void addRecipeToTable(Recipe recipe) {
    table.getItems().addAll(recipe);
  }
}
