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
import no.ntnu.idatt1002.demo.data.Ingredient.RecipeIngredient;
import no.ntnu.idatt1002.demo.data.Recipe;
import no.ntnu.idatt1002.demo.database.DBOperations;

/**
 * Represents the page for viewing detailed information about a specific recipe.
 * This class creates the layout for displaying a recipe's name, instructions, ingredients, and allows
 * adding ingredients to a shopping list.
 */
public class SeeRecipePage {

  /**
   * The VBox layout for the see recipe page.
   * This layout contains the header, recipe details, ingredients, and action buttons.
   */
  protected static VBox seeRecipePageVbox = new VBox();

  /**
   * The table view for displaying a list of recipe ingredients.
   * The table includes columns for ingredient details like name, quantity, and unit.
   */
  private static TableView<RecipeIngredient> table;

  /**
   * The HBox layout for the page header.
   * Contains the recipe name label and applies specific styling.
   */
  private static HBox headerHBox;

  /**
   * The label for displaying the recipe's name in the header.
   */
  private static Label label;

  /**
   * The label for displaying the recipe's instructions.
   */
  private static Label instructionLabel;

  /**
   * The VBox layout for the ingredient box, showing the list of ingredients.
   */
  private static VBox ingredientBox;

  /**
   * Creates and returns the VBox layout for the see recipe page, given a selected recipe.
   * This method initializes the header, recipe content, and action buttons for the page.
   *
   * @param selectedRecipe The selected recipe for which to display detailed information.
   * @return The VBox layout representing the see recipe page.
   */
  protected static VBox getSeeRecipePage(Recipe selectedRecipe){
    headerHBox = new HBox();
    headerHBox.getStyleClass().add("rounded-top-corners");
    headerHBox.getStyleClass().add("header-box");

    label = new Label(selectedRecipe.getRecipeName());
    label.getStyleClass().add("header-label");
    headerHBox.getChildren().add(label);

    headerHBox.setAlignment(Pos.CENTER);
    label.setAlignment(Pos.CENTER);

    //Content boxes
    VBox instructionAndImage = new VBox();

    VBox imageBox = imageBox();
    imageBox.getStyleClass().add("rounded-all-corners");
    imageBox.getStyleClass().add("dropshadow");

    VBox instructionBox = instructionsBox(selectedRecipe);
    instructionBox.getStyleClass().add("rounded-all-corners");
    instructionBox.getStyleClass().add("dropshadow");

    instructionAndImage.getChildren().addAll(imageBox, instructionBox);
    instructionAndImage.setSpacing(20);

    VBox ingredientBox = ingredientBox(selectedRecipe);

    HBox recipeContent = new HBox();
    recipeContent.setStyle("-fx-background-color: #E7EBF5");
    recipeContent.getStyleClass().add("rounded-bottom-corners");
    recipeContent.getChildren().addAll(instructionAndImage, ingredientBox);
    recipeContent.setSpacing(20);
    recipeContent.setPadding(new Insets(20));

    // Buttons
    Button addButton = new Button("Add to Shopping List");
    addButton.getStyleClass().add("clickable-box-extra-large");
    addButton.setStyle("-fx-min-width: 230");
    addButton.setStyle("-fx-max-width: 230");
    addButton.setOnAction(e -> addToShoppingListClicked());

    VBox recipeContentAndHeader = new VBox();
    recipeContentAndHeader.getChildren().addAll(headerHBox, recipeContent);

    seeRecipePageVbox.getChildren().addAll(recipeContentAndHeader, addButton);
    seeRecipePageVbox.setPadding(new Insets(10, 10, 10,10));
    seeRecipePageVbox.setSpacing(10);
    return seeRecipePageVbox;
  }

  /**
   * Creates a VBox layout for the image section of the page.
   * This section contains a label and placeholder for an image.
   *
   * @return The VBox layout for the image section.
   */
  private static VBox imageBox(){
    VBox imageBox = new VBox();

    HBox headerHBox = new HBox();
    headerHBox.getStyleClass().add("main-menu-header-box");
    headerHBox.getStyleClass().add("rounded-top-corners");

    Label label = new Label("Image");
    label.getStyleClass().add("header-label");
    headerHBox.getChildren().add(label);

    headerHBox.setAlignment(Pos.CENTER);
    label.setAlignment(Pos.CENTER);

    HBox mainHBox = new HBox();
    mainHBox.getStyleClass().add("rounded-bottom-corners");
    mainHBox.setStyle("-fx-background-color: #FFFFFF");
    mainHBox.setPadding(new Insets(10,10,10,10));
    mainHBox.setPrefWidth(500);
    mainHBox.setPrefHeight(200);

    mainHBox.getChildren().add(new Label("Image"));
    imageBox.getChildren().addAll(headerHBox, mainHBox);
    return imageBox;
  }

  /**
   * Creates a VBox layout for the instructions section of the page.
   * This section contains a header and the recipe's instructions.
   *
   * @param recipe The recipe for which to display instructions.
   * @return The VBox layout for the instructions section.
   */
  private static VBox instructionsBox(Recipe recipe){
    VBox instructionBox = new VBox();

    HBox headerHBox = new HBox();
    headerHBox.getStyleClass().add("main-menu-header-box");
    headerHBox.getStyleClass().add("rounded-top-corners");

    Label instructionTitle = new Label("Instructions");
    instructionTitle.getStyleClass().add("header-label");
    headerHBox.getChildren().add(instructionTitle);

    headerHBox.setAlignment(Pos.CENTER);
    instructionTitle.setAlignment(Pos.CENTER);

    HBox mainHBox = new HBox();
    mainHBox.getStyleClass().add("rounded-bottom-corners");
    mainHBox.setStyle("-fx-background-color: WHITE");
    mainHBox.setPadding(new Insets(20,20,20,20));
    mainHBox.setPrefWidth(600);
    mainHBox.setPrefHeight(300);


    instructionLabel = new Label(recipe.getInstructions());
    mainHBox.getChildren().add(instructionLabel);

    instructionBox.getChildren().addAll(headerHBox, mainHBox);
    return instructionBox;
  }

  /**
   * Creates a VBox layout for the ingredient section of the page.
   * This section contains a table of recipe ingredients with their details.
   *
   * @param recipe The recipe containing the list of ingredients.
   * @return The VBox layout for the ingredient section.
   */
  private static VBox ingredientBox(Recipe recipe){
    ingredientBox = new VBox();
    ingredientBox.getStyleClass().add("rounded-bottom-corners");
    ingredientBox.getStyleClass().add("dropshadow");

    HBox headerHBox = new HBox();
    headerHBox.getStyleClass().add("main-menu-header-box");
    headerHBox.getStyleClass().add("rounded-top-corners");


    Label label = new Label("Ingredients");
    label.getStyleClass().add("header-label");
    headerHBox.getChildren().add(label);

    headerHBox.setAlignment(Pos.CENTER);
    label.setAlignment(Pos.CENTER);
    headerHBox.setPrefWidth(300);

    TableColumn<RecipeIngredient, String> nameColumn = new TableColumn<>("Name");
    nameColumn.setMinWidth(200);
    nameColumn.setCellValueFactory(new PropertyValueFactory<>("name"));

    TableColumn<RecipeIngredient, Double> quantityColumn = new TableColumn<>("Amount");
    quantityColumn.setMinWidth(100);
    quantityColumn.setCellValueFactory(new PropertyValueFactory<>("quantityRequired"));

    TableColumn<RecipeIngredient, String> unitColumn = new TableColumn<>("Unit");
    unitColumn.setMinWidth(100);
    unitColumn.setCellValueFactory(new PropertyValueFactory<>("unit"));

    table = new TableView<>();
    ObservableList<RecipeIngredient> ingredients = FXCollections.observableArrayList();
    ingredients.addAll(recipe.getIngredients().getList().values());
    table.setItems(ingredients);
    table.setPrefHeight(550);

    table.getColumns().addAll(nameColumn, quantityColumn, unitColumn);

    ingredientBox.getChildren().addAll(headerHBox, table);
    return ingredientBox;
  }


  /**
   * Handles the action when the "Add to Shopping List" button is clicked.
   * This method adds ingredients to the shopping list if they are not in inventory or their inventory
   * quantity is insufficient.
   */
  public static void addToShoppingListClicked(){
    for (RecipeIngredient item : table.getItems()){
      if (!DBOperations.inventory.searchInventory(item.getName())){
        DBOperations.shoppingList.addFromRecipe(item, DBOperations.ingredientRegister);
      } else if (DBOperations.inventory.getQuantity(item.getName()) < item.getQuantityRequired()) {
        DBOperations.shoppingList.addFromRecipeIfInInventory(item, DBOperations.inventory);
      }
    }
    ShoppingListPage.updateShoppingList();
  }

  /**
   * Updates the content of the see recipe page with a new recipe.
   * This method changes the recipe's name, instructions, and ingredients in the table view.
   *
   * @param recipe The recipe to update in the see recipe page.
   */
  public static void updateRecipePage(Recipe recipe){
    if (seeRecipePageVbox.getChildren().isEmpty()) {
      seeRecipePageVbox.getChildren().add(getSeeRecipePage(recipe));
    } else {
      // If it already contains children, replace the existing content
      label.setText(recipe.getRecipeName());

      instructionLabel.setText(recipe.getInstructions());

      ObservableList<RecipeIngredient> ingredients = FXCollections.observableArrayList();
      ingredients.addAll(recipe.getIngredients().getList().values());
      table.setItems(ingredients);
    }
  }
}
