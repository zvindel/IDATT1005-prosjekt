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

/**
 * A class representing the GUI page for editing an existing recipe. This class provides
 * functionality to modify and save updates to recipes including their ingredients and instructions.
 */
public class EditRecipePage {

  protected static VBox editRecipePage = new VBox();

  /**
   * Constructs and returns the VBox containing the layout for the recipe editing page.
   *
   * @param selectedRecipe The recipe to be edited.
   * @return A VBox containing all UI components for editing a recipe.
   */
  protected static VBox getEditRecipePage(Recipe selectedRecipe) {
    HBox headerHBox = new HBox();
    headerHBox.getStyleClass().add("rounded-top-corners");
    headerHBox.getStyleClass().add("header-box");

    Label label = new Label(selectedRecipe.getRecipeName());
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
    Button addButton = new Button("Save Recipe");
    addButton.getStyleClass().add("clickable-box-large");
    addButton.setOnAction(e -> saveRecipeButtonClicked());

    HBox buttonHBox = new HBox();
    buttonHBox.getChildren().addAll(addButton);
    buttonHBox.setSpacing(10);

    VBox recipeContentAndHeader = new VBox();
    recipeContentAndHeader.getChildren().addAll(headerHBox, recipeContent);

    editRecipePage.getChildren().addAll(recipeContentAndHeader, buttonHBox);
    editRecipePage.setPadding(new Insets(10, 10, 10,10));
    editRecipePage.setSpacing(10);
    return editRecipePage;
  }

  /**
   * Creates a VBox representing the image section on the recipe edit page.
   *
   * @return A VBox containing the image section components.
   */
  private static VBox imageBox(){
    VBox imageBox = new VBox();

    HBox headerHBox = new HBox();
    headerHBox.getStyleClass().add("main-menu-header-box");
    headerHBox.getStyleClass().add("rounded-top-corners");

    Label label = new Label("add Image");
    label.getStyleClass().add("header-label");
    headerHBox.getChildren().add(label);

    headerHBox.setAlignment(Pos.CENTER);
    label.setAlignment(Pos.CENTER);

    HBox mainHBox = new HBox();
    mainHBox.getStyleClass().add("rounded-bottom-corners");
    mainHBox.setStyle("-fx-background-color: WHITE");
    mainHBox.setPadding(new Insets(10,10,10,10));
    mainHBox.setPrefWidth(500);
    mainHBox.setPrefHeight(200);

    mainHBox.getChildren().add(new Label("Insert Image"));
    imageBox.getChildren().addAll(headerHBox, mainHBox);
    return imageBox;
  }

  /**
   * Creates a VBox representing the instructions section for the selected recipe.
   * This section displays and allows editing of the recipe's instructions.
   *
   * @param recipe The recipe whose instructions are to be displayed and edited.
   * @return A VBox containing the instructions section components.
   */
  private static VBox instructionsBox(Recipe recipe){
    VBox instructionBox = new VBox();

    HBox headerHBox = new HBox();
    headerHBox.getStyleClass().add("main-menu-header-box");
    headerHBox.getStyleClass().add("rounded-top-corners");

    Label label = new Label("add Instructions");
    label.getStyleClass().add("header-label");
    headerHBox.getChildren().add(label);

    headerHBox.setAlignment(Pos.CENTER);
    label.setAlignment(Pos.CENTER);

    HBox mainHBox = new HBox();
    mainHBox.getStyleClass().add("rounded-bottom-corners");
    mainHBox.setStyle("-fx-background-color: WHITE");
    mainHBox.setPadding(new Insets(10,10,10,10));
    mainHBox.setPrefWidth(600);
    mainHBox.setPrefHeight(300);

    mainHBox.getChildren().add(new Label(recipe.getInstructions()));

    instructionBox.getChildren().addAll(headerHBox, mainHBox);
    return instructionBox;
  }

  /**
   * Creates a VBox representing the ingredients section on the recipe edit page.
   * This section lists ingredients and allows editing of their quantities.
   *
   * @param recipe The recipe whose ingredients are to be displayed and edited.
   * @return A VBox containing the ingredients section components.
   */
  private static VBox ingredientBox(Recipe recipe){
    VBox ingredientBox = new VBox();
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

    TableView<RecipeIngredient> table = new TableView<>();
    table.getStyleClass().add("table-view");
    table.setEditable(true);
    table.getStyleClass().add("rounded-bottom-corners");

    ObservableList<RecipeIngredient> ingredients = FXCollections.observableArrayList();
    ingredients.addAll(recipe.getIngredients().getList().values());
    table.setItems(ingredients);
    table.setPrefHeight(550);

    table.getColumns().addAll(nameColumn, quantityColumn);

    ingredientBox.getChildren().addAll(headerHBox, table);
    return ingredientBox;
  }

  /**
   * Handles the action when the 'Save Recipe' button is clicked.
   * This method should implement saving the modified recipe details to the database or other storage.
   */
  public static void saveRecipeButtonClicked(){
  }
}
