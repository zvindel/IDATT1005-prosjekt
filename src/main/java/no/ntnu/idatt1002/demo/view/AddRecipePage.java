package no.ntnu.idatt1002.demo.view;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.control.cell.TextFieldTableCell;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.util.converter.DoubleStringConverter;
import no.ntnu.idatt1002.demo.data.Ingredient.Ingredient;
import no.ntnu.idatt1002.demo.data.Ingredient.RecipeIngredient;
import no.ntnu.idatt1002.demo.data.Recipe;
import no.ntnu.idatt1002.demo.data.ValidateInput;
import no.ntnu.idatt1002.demo.data.exceptions.IllegalStringException;
import no.ntnu.idatt1002.demo.data.exceptions.IllegalUnitException;
import no.ntnu.idatt1002.demo.data.exceptions.NegativeNumberException;
import no.ntnu.idatt1002.demo.data.exceptions.NotDoubleException;
import no.ntnu.idatt1002.demo.database.DBOperations;
import no.ntnu.idatt1002.demo.repo.RecipeIngredientRegister;

/**
 * A class representing the GUI page for adding a new recipe. This page includes functionality for
 * entering recipe information, adding ingredients to a recipe, and saving the recipe to a database.
 */
public class AddRecipePage {
  protected static VBox addRecipePage = new VBox();
  private static TextField inputToAddPage;
  private static  TableView<RecipeIngredient> table;
  private static TextField nameInput;
  private static TextField amountInput;
  private static TextField unitInput;
  private static TextField categoryInput;
  private static TextField instructionsInput;
  private static TextField recipeNameInput;
  protected static RecipeIngredientRegister recipeIngredientRegister = new RecipeIngredientRegister();

  /**
   * Constructs and returns the VBox containing the entire layout of the Add Recipe page.
   *
   * @return A VBox containing all UI components for adding a recipe.
   */
  protected static VBox getAddRecipePage(){
    HBox headerHBox = new HBox();
    headerHBox.getStyleClass().add("rounded-top-corners");
    headerHBox.getStyleClass().add("header-box");

    recipeNameInput = new TextField();
    recipeNameInput.getStyleClass().add("input-field");
    headerHBox.getChildren().add(inputToAddPage("Recipe Name", 50, 20, recipeNameInput));

    headerHBox.setAlignment(Pos.CENTER);

    //Content boxes
    VBox instructionAndImage = new VBox();

    VBox imageBox = imageBox();
    imageBox.getStyleClass().add("rounded-all-corners");
    imageBox.getStyleClass().add("dropshadow");

    VBox instructionBox = instructionsBox();
    instructionBox.getStyleClass().add("rounded-all-corners");
    instructionBox.getStyleClass().add("dropshadow");

    instructionAndImage.getChildren().addAll(imageBox, instructionBox);
    instructionAndImage.setSpacing(20);

    VBox ingredientBox = ingredientBox();

    HBox recipeContent = new HBox();
    recipeContent.setStyle("-fx-background-color: #E7EBF5");
    recipeContent.getStyleClass().add("rounded-bottom-corners");
    recipeContent.getChildren().addAll(instructionAndImage, ingredientBox);
    recipeContent.setMinHeight(505);
    recipeContent.setMaxHeight(505);
    recipeContent.setSpacing(20);
    recipeContent.setPadding(new Insets(20));

    // Buttons
    Button addButton = new Button("Save Recipe");
    addButton.getStyleClass().add("clickable-box-large");
    addButton.setOnAction(e -> saveButtonClicked());

    HBox buttonHBox = new HBox(10);
    buttonHBox.getChildren().addAll(addButton);
    buttonHBox.setSpacing(10);

    VBox recipeContentAndHeader = new VBox();
    recipeContentAndHeader.getChildren().addAll(headerHBox, recipeContent);

    addRecipePage.getChildren().addAll(recipeContentAndHeader, buttonHBox);
    addRecipePage.setPadding(new Insets(10, 10, 10,10));
    addRecipePage.setSpacing(10);

    return addRecipePage;
  }

  /**
   * Creates a formatted HBox for input fields on the add recipe page.
   *
   * @param input The placeholder text for the TextField.
   * @param minWidth The minimum width of the TextField.
   * @param minHeight The minimum height of the TextField.
   * @param inputToAddPage The TextField to be formatted.
   * @return A formatted HBox containing the TextField.
   */
  private static HBox inputToAddPage(String input, int minWidth, int minHeight, TextField inputToAddPage) {
    inputToAddPage.setPromptText(input);
    inputToAddPage.setAlignment(Pos.TOP_LEFT);
    inputToAddPage.setMinWidth(minWidth);
    inputToAddPage.setMinHeight(minHeight);

    HBox hBox = new HBox();
    hBox.setPadding(new Insets(10,10,10,10));
    hBox.setSpacing(10);
    hBox.getChildren().addAll(inputToAddPage);

    return hBox;
  }

  /**
   * Constructs the image section of the recipe page.
   *
   * @return A VBox containing the components for the image section.
   */
  public static VBox imageBox(){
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
    mainHBox.setStyle("-fx-background-color: WHITE");
    mainHBox.setPadding(new Insets(10,10,10,10));
    mainHBox.setPrefWidth(500);
    mainHBox.setPrefHeight(200);

    Button insertImage = new Button("Insert image");

    mainHBox.getChildren().add(insertImage);
    mainHBox.setAlignment(Pos.CENTER);
    imageBox.getChildren().addAll(headerHBox, mainHBox);
    return imageBox;
  }

  /**
   * Constructs the instructions section of the recipe page.
   *
   * @return A VBox containing the components for the instructions section.
   */
  public static VBox instructionsBox(){
    VBox instructionBox = new VBox();

    HBox headerHBox = new HBox();
    headerHBox.getStyleClass().add("main-menu-header-box");
    headerHBox.getStyleClass().add("rounded-top-corners");

    Label label = new Label("Instructions");
    label.getStyleClass().add("header-label");
    headerHBox.getChildren().add(label);

    headerHBox.setAlignment(Pos.CENTER);
    label.setAlignment(Pos.CENTER);

    HBox mainHBox = new HBox();
    mainHBox.getStyleClass().add("rounded-bottom-corners");
    mainHBox.setStyle("-fx-background-color: WHITE");
    mainHBox.setPadding(new Insets(20,20,20,20));
    mainHBox.setPrefWidth(600);
    mainHBox.setPrefHeight(300);

    instructionsInput = new TextField();
    mainHBox.getChildren().add(inputToAddPage("Write instructions", 520, 225, instructionsInput));

    instructionBox.getChildren().addAll(headerHBox, mainHBox);
    return instructionBox;
  }

  /**
   * Constructs the ingredients section of the recipe page, including input fields and a table to display added ingredients.
   *
   * @return A VBox containing the components for the ingredients section.
   */
  public static VBox ingredientBox(){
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
    quantityColumn.setCellFactory(TextFieldTableCell.forTableColumn(new DoubleStringConverter()));

    TableColumn<RecipeIngredient, String> unitColumn = new TableColumn<>("Unit");
    unitColumn.setMinWidth(100);
    unitColumn.setCellValueFactory(new PropertyValueFactory<>("unit"));

    table = new TableView<>();
    table.getStyleClass().add("rounded-bottom-corners");
    table.getStyleClass().add("table-view");
    table.setEditable(true);

    table.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);

    ObservableList<RecipeIngredient> ingredients = FXCollections.observableArrayList();
    //recipeIngredientRegister.addAll(recipe.getIngredients().getList().values());
    table.setItems(ingredients);
    table.setPrefHeight(400);

    table.getColumns().addAll(nameColumn, quantityColumn, unitColumn);

    Button addButton = new Button("Add to ingredient table");
    VBox buttonVBox = new VBox(10);
    buttonVBox.getChildren().addAll(addButton);
    buttonVBox.setSpacing(10);
    buttonVBox.setPadding(new Insets(10,10,10,10));
    addButton.setOnAction(e -> addIngredientButtonClicked());

    nameInput = new TextField();
    nameInput.getStyleClass().add("input-field-small");

    amountInput = new TextField();
    amountInput.getStyleClass().add("input-field-small");

    unitInput = new TextField();
    unitInput.getStyleClass().add("input-field-small");

    categoryInput = new TextField();
    categoryInput.getStyleClass().add("input-field-small");

    HBox inputHBox = new HBox();
    inputHBox.getChildren().addAll(
            inputToAddPage("Amount", 20, 20, amountInput),
            inputToAddPage("Unit", 20, 20, unitInput));
    ingredientBox.getChildren().addAll(headerHBox, table,
        inputToAddPage("Name", 20, 20, nameInput),
        inputToAddPage("Category", 20, 20, categoryInput),
            inputHBox,
        buttonVBox);

    return ingredientBox;
  }

  /**
   * Handles the action when the 'Add Ingredient' button is clicked, adding a new ingredient to the recipe.
   */
  private static void addIngredientButtonClicked() {

    String name = null;
    double amount = 0;
    String unit = null;
    String category = null;
    try {
      name = ValidateInput.validateString(nameInput.getText());

    } catch (IllegalStringException e) {
      ValidateInput.wrongInputMessage(e);
      nameInput.clear();
      return;
    } try {
      amount = ValidateInput.validateAmount(amountInput.getText());
    } catch (NotDoubleException | NegativeNumberException e){
      ValidateInput.wrongInputMessage(e);
      amountInput.clear();
      return;
    } try {
      category = ValidateInput.validateString(categoryInput.getText());
    } catch (IllegalStringException e) {
      ValidateInput.wrongInputMessage(e);
      unitInput.clear();
      categoryInput.clear();
      return;
    } try {
      unit = ValidateInput.validateUnit(unitInput.getText());
    } catch (IllegalStringException | IllegalUnitException e) {
      ValidateInput.wrongInputMessage(e);
      unitInput.clear();
      return;
    }

    Ingredient inputIngredient;
    try {
      inputIngredient = DBOperations.ingredientRegister.getIngredient(name);
    } catch (IllegalArgumentException e) {
      inputIngredient = new Ingredient(name, category, unit);
      DBOperations.ingredientRegister.add(inputIngredient);
    }

      RecipeIngredient ingredient = new RecipeIngredient(inputIngredient, amount);
      recipeIngredientRegister.add(ingredient);
      table.getItems().addAll(ingredient);

    // Add to table and clear inputs
    nameInput.clear();
    amountInput.clear();
    unitInput.clear();
    categoryInput.clear();
  }

  /**
   * Handles the action when the 'Save Recipe' button is clicked,
   * saving the new recipe to the database and updating the UI accordingly.
   */
  private static void saveButtonClicked() {
    // Get the input
    String name = recipeNameInput.getText();
    String instructions = instructionsInput.getText();

    // Get the recipeIngredientRegister
    //ObservableList<RecipeIngredient> recipeIngredientRegister = table.getItems();
    Recipe recipe = new Recipe(name, instructions, recipeIngredientRegister);
    DBOperations.recipeRegister.add(recipe);
    RecipesPage.addRecipeToTable(recipe);

    // Clear the inputs
    recipeNameInput.clear();
    instructionsInput.clear();
    table.getItems().clear();
    recipeIngredientRegister = new RecipeIngredientRegister();


    //table.getItems().clear();
  }

  /**
   * Clears all input fields and resets the state of the Add Recipe page.
   * This method is used to reset the Add Recipe page to its initial state.
   */
  public static void clearAddRecipePage(){
    recipeNameInput.clear();
    instructionsInput.clear();
    table.getItems().clear();
    recipeIngredientRegister = new RecipeIngredientRegister();
  }
}
