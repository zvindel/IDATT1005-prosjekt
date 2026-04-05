package no.ntnu.idatt1002.demo.view;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.collections.ObservableSet;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.control.cell.CheckBoxTableCell;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import no.ntnu.idatt1002.demo.data.Ingredient.Ingredient;
import no.ntnu.idatt1002.demo.data.Ingredient.ShoppingListIngredient;
import no.ntnu.idatt1002.demo.data.ValidateInput;
import no.ntnu.idatt1002.demo.data.exceptions.IllegalStringException;
import no.ntnu.idatt1002.demo.data.exceptions.IllegalUnitConversionException;
import no.ntnu.idatt1002.demo.data.exceptions.NegativeNumberException;
import no.ntnu.idatt1002.demo.data.exceptions.NotDoubleException;
import no.ntnu.idatt1002.demo.database.DBOperations;
import no.ntnu.idatt1002.demo.repo.IngredientRegister;
import no.ntnu.idatt1002.demo.repo.Inventory;
import no.ntnu.idatt1002.demo.repo.ShoppingList;

import java.util.Map;

import static no.ntnu.idatt1002.demo.database.DBOperations.inventory;
import static no.ntnu.idatt1002.demo.database.DBOperations.shoppingList;

/**
 * Represents the page for managing the shopping list in the Food Planner application.
 * This class creates the layout for displaying and manipulating the shopping list, including
 * adding, deleting, and updating items.
 */
public class ShoppingListPage {

  /**
   * TextField for inputting the name of a new shopping list item.
   */
  static TextField nameInput;

  /**
   * TextField for inputting the unit of a new shopping list item.
   */
  static TextField unitInput;

  /**
   * TextField for inputting the category of a new shopping list item.
   */
  static TextField categoryInput;

  /**
   * TextField for inputting the quantity or amount of a new shopping list item.
   */
  static TextField amountInput;

  /**
   * TableView for displaying shopping list items.
   * This table includes columns for item name, category, quantity, and unit, with an option to mark items as bought.
   */
  protected static TableView<ShoppingListIngredient> table;

  /**
   * Creates and returns the VBox layout for the shopping list page.
   * This method sets up the header, table view, and input fields for managing the shopping list.
   *
   * @return The VBox layout representing the shopping list page.
   */
  public static VBox shoppingListPage() {
    VBox root = new VBox();
    HBox headerHBox = new HBox();
    headerHBox.getStyleClass().add("rounded-top-corners");
    headerHBox.getStyleClass().add("header-box");

    Label label = new Label("Shopping List");
    label.getStyleClass().add("header-label");
    headerHBox.getChildren().add(label);

    headerHBox.setAlignment(Pos.CENTER);
    label.setAlignment(Pos.CENTER);

    root.getChildren().addAll(headerHBox, tableViewShoppingList(), inputShoppingListIngredient());
    root.setPadding(new Insets(10,10,10,10));

    return root;
  }

  /**
   * Creates and returns the TableView for the shopping list.
   * This method sets up the table with appropriate columns and populates it with shopping list items.
   *
   * @return The TableView representing the shopping list.
   */
  public static TableView<ShoppingListIngredient> tableViewShoppingList() {
    table = new TableView<>();
    table.getStyleClass().add("rounded-bottom-corners");
    table.getStyleClass().add("table-view");
    table.setEditable(true);

    TableColumn<ShoppingListIngredient, String> nameColumn = new TableColumn<>("Item");
    nameColumn.setMinWidth(110);
    nameColumn.setCellValueFactory(new PropertyValueFactory<>("name"));

    TableColumn<ShoppingListIngredient, String> categoryColumn = new TableColumn<>("Category");
    categoryColumn.setMinWidth(110);
    categoryColumn.setCellValueFactory(new PropertyValueFactory<>("category"));

    TableColumn<ShoppingListIngredient, Double> amountColumn = new TableColumn<>("Amount");
    amountColumn.setMinWidth(110);
    amountColumn.setCellValueFactory(new PropertyValueFactory<>("quantityNeeded"));

    TableColumn<ShoppingListIngredient, String> unitColumn = new TableColumn<>("Unit");
    unitColumn.setMinWidth(110);
    unitColumn.setCellValueFactory(new PropertyValueFactory<>("unit"));

    TableColumn<ShoppingListIngredient, Boolean> checkBoxColumn = new TableColumn<>("Bought");
    checkBoxColumn.setMinWidth(110);
    checkBoxColumn.setCellValueFactory(new PropertyValueFactory<>("bought"));
    checkBoxColumn.setCellFactory(CheckBoxTableCell.forTableColumn(checkBoxColumn));

    table.setItems(getIngredient());
    table.getColumns().addAll(nameColumn, categoryColumn, amountColumn, unitColumn, checkBoxColumn);

    table.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);

    return table;
  }

  /**
   * Creates and returns the HBox layout for input fields to add new shopping list items.
   * This method sets up text fields and buttons for adding, updating, and deleting shopping list items.
   *
   * @return The HBox layout for inputting shopping list ingredients.
   */
  public static HBox inputShoppingListIngredient() {
    HBox inputHBox = new HBox();
    inputHBox.setPadding(new Insets(10, 10, 10, 0));
    inputHBox.setSpacing(13);

    nameInput = new TextField();
    nameInput.setPromptText("Name");
    nameInput.getStyleClass().add("input-field");
    nameInput.setMinWidth(200);
    nameInput.setMaxWidth(200);

    categoryInput = new TextField();
    categoryInput.setPromptText("Category");
    categoryInput.getStyleClass().add("input-field");
    nameInput.setMinWidth(200);
    nameInput.setMaxWidth(200);

    amountInput = new TextField();
    amountInput.setPromptText("Amount");
    amountInput.getStyleClass().add("input-field");
    amountInput.setMinWidth(120);
    amountInput.setMaxWidth(120);

    unitInput = new TextField();
    unitInput.setPromptText("Unit");
    unitInput.getStyleClass().add("input-field");
    unitInput.setMinWidth(100);
    unitInput.setMaxWidth(100);

    Button addButton = new Button("Add");
    addButton.getStyleClass().add("clickable-box");
    addButton.setOnAction(e -> addButtonClicked());

    Button deleteButton = new Button("Delete");
    deleteButton.getStyleClass().add("clickable-box");
    deleteButton.setOnAction(e -> deleteButtonClicked());

    Button updateButton = new Button("Update");
    updateButton.getStyleClass().add("clickable-box");
    updateButton.setOnAction(e -> updateButtonClicked());

    inputHBox.getChildren().addAll(nameInput, categoryInput, amountInput, unitInput, addButton, deleteButton, updateButton);

    return inputHBox;
  }

  /**
   * Handles the action when the "Add" button is clicked.
   * This method validates input and adds a new item to the shopping list or updates an existing one.
   */
  private static void addButtonClicked() {
    // Get the input
    String name = null;
    try {
      name = ValidateInput.validateString(nameInput.getText());
    } catch (IllegalStringException e) {
      ValidateInput.wrongInputMessage(e);
      nameInput.clear();
      return;
    }
    String category = null;
    try {
      category = ValidateInput.validateString(categoryInput.getText());
    } catch (IllegalStringException e) {
      ValidateInput.wrongInputMessage(e);
      categoryInput.clear();
      return;
    }
    String unit = null;
    try {
      unit = ValidateInput.validateString(unitInput.getText());
    } catch (IllegalStringException e) {
      ValidateInput.wrongInputMessage(e);
      unitInput.clear();
      return;
    }
    double amount = 0;
    try {
      amount = ValidateInput.validateAmount(amountInput.getText());
    } catch (NotDoubleException | NegativeNumberException e) {
      ValidateInput.wrongInputMessage(e);
      amountInput.clear();
      return;
    }


    Ingredient inputIngredient;
    try {
      inputIngredient = DBOperations.ingredientRegister.getIngredient(name);
      if (!category.equals(inputIngredient.getCategory())) {
        inputIngredient.setCategory(category);
      }
      if (!ValidateInput.validateUnit(unit, inputIngredient.getUnit())) {
        amount = ValidateInput.validateUnit(unit, inputIngredient.getUnit(), amount);
      }
    } catch (IllegalUnitConversionException e) {
      ValidateInput.wrongInputMessage(e);
      unitInput.clear();
      return;
    } catch (IllegalArgumentException e) {
      // If ingredient doesn't exist, create a new one
      inputIngredient = new Ingredient(name, category, unit);
      DBOperations.ingredientRegister.add(inputIngredient);
    }

    // Create shopping list ingredient
    ShoppingListIngredient shoppingListIngredient;
    try{
      shoppingListIngredient = DBOperations.shoppingList.getItem(name);
      shoppingListIngredient.addQuantity(amount);
      table.getItems().set(table.getItems().indexOf(shoppingListIngredient), shoppingListIngredient);
    } catch (IllegalArgumentException e){
      shoppingListIngredient = new ShoppingListIngredient(inputIngredient, amount);
      DBOperations.shoppingList.addToList(shoppingListIngredient);
      table.getItems().addAll(shoppingListIngredient);
    }

    // Clear input fields
    nameInput.clear();
    categoryInput.clear();
    amountInput.clear();
    unitInput.clear();
  }

  /**
   * Handles the action when the "Delete" button is clicked.
   * This method deletes selected items from the shopping list and updates the table.
   */
  private static void deleteButtonClicked() {
    ObservableList<ShoppingListIngredient> ingredientSelected, allIngredients;
    allIngredients = table.getItems();
    ingredientSelected = table.getSelectionModel().getSelectedItems();

    ingredientSelected.forEach(allIngredients::remove);
  }

  /**
   * Handles the action when the "Update" button is clicked.
   * This method marks items as bought, updates the inventory, and removes bought items from the table.
   */
  private static void updateButtonClicked() {
    ObservableList<ShoppingListIngredient> itemsToRemove = FXCollections.observableArrayList();

    IngredientRegister ingredientRegister = DBOperations.ingredientRegister;

    for (ShoppingListIngredient item : table.getItems()) {
      if (item.isBought()) {
        DBOperations.inventory.addFromShoppingList(item, ingredientRegister);
        itemsToRemove.add(item);

        DBOperations.shoppingList.removeFromList(item.getName());
      }
    }

    table.getItems().removeAll(itemsToRemove);
    InventoryPage.updateInventoryView();
  }

  /**
   * Retrieves the list of shopping list items.
   * This method fetches the shopping list items from the database and returns them as an ObservableList.
   *
   * @return An ObservableList containing the shopping list items.
   */
  public static ObservableList<ShoppingListIngredient> getIngredient() {
    ObservableList<ShoppingListIngredient> ingredients = FXCollections.observableArrayList();

    ShoppingList shoppingList = DBOperations.shoppingList;

    Map<String, ShoppingListIngredient> items = shoppingList.getList();

    ingredients.addAll(items.values());

    return ingredients;
  }

  /**
   * Updates the shopping list table with current items.
   * This method refreshes the table view with the latest shopping list items.
   */
  public static void updateShoppingList() {
    table.setItems(getIngredient());
    table.refresh();
  }
}
