package no.ntnu.idatt1002.demo.view;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import no.ntnu.idatt1002.demo.data.Ingredient.Ingredient;
import no.ntnu.idatt1002.demo.data.Ingredient.InventoryIngredient;
import no.ntnu.idatt1002.demo.data.ValidateInput;
import no.ntnu.idatt1002.demo.data.exceptions.*;
import no.ntnu.idatt1002.demo.database.DBOperations;
import no.ntnu.idatt1002.demo.repo.Inventory;

import java.util.Map;

/**
 * Provides a user interface for managing the inventory of ingredients, allowing users to add,
 * delete, and update ingredient amounts directly from a graphical interface.
 */
public class InventoryPage {

  static TextField nameInput;
  static TextField amountInput;
  static TextField unitInput;
  static TextField categoryInput;
  protected static TableView<InventoryIngredient> table;
  static VBox root;
  static HBox changeAmountHBox = new HBox();

  /**
   * Constructs the main layout of the inventory page, combining various UI components.
   *
   * @return A VBox containing all elements for the inventory management interface.
   */
  public static VBox inventoryPage() {
    root = new VBox();

    HBox headerHBox = new HBox();
    headerHBox.getStyleClass().add("rounded-top-corners");
    headerHBox.getStyleClass().add("header-box");

    Label label = new Label("Inventory");
    label.getStyleClass().add("header-label");
    headerHBox.getChildren().add(label);

    headerHBox.setAlignment(Pos.CENTER);
    label.setAlignment(Pos.CENTER);

    // idea: find out which date it is from java
    // and then put the picture of the dish that day on the display

    root.getChildren().addAll(headerHBox, tableViewInventory(), inputIngredient());
    root.setPadding(new Insets(10,10,10,10));

    return root;
  }

  /**
   * Creates a TableView for displaying inventory ingredients.
   *
   * @return A configured TableView with columns for item details like name, amount, unit, and category.
   */
  private static TableView<InventoryIngredient> tableViewInventory() {
    table = new TableView<>();
    table.getStyleClass().add("rounded-bottom-corners");
    table.getStyleClass().add("table-view");
    table.setEditable(true);

    TableColumn<InventoryIngredient, String> nameColumn = new TableColumn<>("Item");
    nameColumn.setMinWidth(110);
    nameColumn.setCellValueFactory(new PropertyValueFactory<>("name"));

    TableColumn<InventoryIngredient, String> amountColumn = new TableColumn<>("Amount"); //Burde denne være double og ikke string?
    amountColumn.setMinWidth(110);
    amountColumn.setCellValueFactory(new PropertyValueFactory<>("quantity"));

    TableColumn<InventoryIngredient, String> unitColumn = new TableColumn<>("Unit");
    unitColumn.setMinWidth(110);
    unitColumn.setCellValueFactory(new PropertyValueFactory<>("unit"));

    TableColumn<InventoryIngredient, String> categoryColumn = new TableColumn<>("Category");
    categoryColumn.setMinWidth(110);
    categoryColumn.setCellValueFactory(new PropertyValueFactory<>("category"));

    TableColumn<InventoryIngredient, String> notifyColumn = new TableColumn<>("Notify if low");
    notifyColumn.setMinWidth(130);
    //notifyColumn.setCellValueFactory(new PropertyValueFactory<>("notify"));

    table.setItems(getInventory());
    table.getColumns().addAll( nameColumn, amountColumn,  unitColumn, categoryColumn, notifyColumn);

    table.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);

    return table;
  }

  /**
   * Creates an HBox containing input fields and buttons for adding, deleting, and changing amounts of inventory items.
   *
   * @return An HBox with configured input fields and operational buttons.
   */
  private static HBox inputIngredient() {
    // Inputs
    nameInput = new TextField();
    nameInput.setPromptText("Name");
    nameInput.getStyleClass().add("input-field");
    nameInput.setMinWidth(200);
    nameInput.setMaxWidth(200);

    categoryInput = new TextField();
    categoryInput.setPromptText("Category");
    categoryInput.getStyleClass().add("input-field");
    categoryInput.setMinWidth(200);
    categoryInput.setMaxWidth(200);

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

    // Buttons
    Button addButton = new Button("Add");
    addButton.getStyleClass().add("clickable-box");
    addButton.setOnAction(e -> addButtonClicked());

    Button deleteButton = new Button("Delete");
    deleteButton.getStyleClass().add("clickable-box");
    deleteButton.setOnAction(e -> deleteButtonClicked());

    Button changeAmountButton = new Button("Change Amount");
    changeAmountButton.getStyleClass().add("clickable-box-large");
    changeAmountButton.setOnAction(e -> changeAmountButtonClicked());



    HBox hBox = new HBox();
    hBox.setPadding(new Insets(10,10,10,0));
    hBox.setSpacing(13);
    hBox.getChildren().addAll(nameInput, amountInput, unitInput, categoryInput,
        addButton, deleteButton, changeAmountButton);

    return hBox;
  }

  /**
   * Handles the action for the 'Add' button click, adding a new inventory item based on the input fields.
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
      unit = ValidateInput.validateUnit(unitInput.getText());
    } catch (IllegalStringException | IllegalUnitException e) {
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

    //Get ingredient from ingredientRegister or create new ingredient and make sure the category and unit is updated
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
      inputIngredient = new Ingredient(name, category, unit);
      DBOperations.ingredientRegister.add(inputIngredient);
    }

    //get ingredient from inventory or create new inventoryIngredient and make sure the amount is right
    InventoryIngredient ingredient;
    try{
       ingredient = DBOperations.inventory.getIngredient(name);
       ingredient.addQuantity(amount);
       table.getItems().set(table.getItems().indexOf(ingredient), ingredient);
    } catch (IllegalArgumentException e) {
      ingredient = new InventoryIngredient(inputIngredient, amount);
      DBOperations.inventory.addToInventory(ingredient);
      table.getItems().addAll(ingredient);
    }

    // Add to table and clear inputs
    nameInput.clear();
    amountInput.clear();
    unitInput.clear();
    categoryInput.clear();
  }

  /**
   * Handles the action for the 'Delete' button click, removing selected inventory items.
   */
  private static void deleteButtonClicked() {
    ObservableList<InventoryIngredient> ingredientSelected, allIngredients;
    allIngredients = table.getItems();
    ingredientSelected = table.getSelectionModel().getSelectedItems();

    ingredientSelected.forEach(item -> {
      DBOperations.inventory.deleteFromInventory(item);
      allIngredients.remove(item);
    });


  }

  /**
   * Handles the action for the 'Change Amount' button click, updating the amount for selected inventory items.
   */
  private static void changeAmountButtonClicked() {
    if (!changeAmountHBox.getChildren().isEmpty()) {
      changeAmountHBox.getChildren().clear();
    }

    TextField newAmountValue = new TextField();
    newAmountValue.getStyleClass().add("input-field");
    newAmountValue.setPromptText("Change Amount");
    newAmountValue.setMinWidth(200);
    newAmountValue.setMaxWidth(200);

    Button updateButton = new Button("Update");
    updateButton.getStyleClass().add("clickable-box");
    updateButton.setOnAction(e -> {
      ObservableList<InventoryIngredient> ingredientSelected = table.getSelectionModel().getSelectedItems();
      try {
        ingredientSelected.forEach(ingredient -> ingredient.setQuantity(ValidateInput.validateAmount(newAmountValue.getText())));
      } catch (NotDoubleException | NegativeNumberException ex) {
        ValidateInput.wrongInputMessage(ex);
        newAmountValue.clear();
        return;
      }
      ingredientSelected.forEach(ingredient -> table.getItems().set(table.getItems().indexOf(ingredient), ingredient));
      changeAmountHBox.getChildren().clear();
    });

    changeAmountHBox.setPadding(new Insets(0,0,0,0));
    changeAmountHBox.setSpacing(13);
    changeAmountHBox.getChildren().addAll(newAmountValue, updateButton);

    root.getChildren().add(changeAmountHBox);
  }


  /**
   * Retrieves the current inventory as an ObservableList for display in the TableView.
   *
   * @return ObservableList of InventoryIngredient representing the current inventory.
   */
  private static ObservableList<InventoryIngredient> getInventory() {
    ObservableList<InventoryIngredient> inventories = FXCollections.observableArrayList();
    //Ingredient ingredient = new Ingredient("Banana", "Fruit", "Stk");
    //inventories.add(new InventoryIngredient(ingredient, 2));
    //inventories.add(new InventoryIngredient(ingredient, 2));
    //inventories.add(new InventoryIngredient(ingredient, 2));
    //inventories.add(new InventoryIngredient(ingredient, 2));

    // Hent alle ingrediensene fra lageret og legg dem til i listen
    // inventories.addAll(DBOperations.inventory.getList().values());

    Inventory inventory = DBOperations.inventory;
    Map<String, InventoryIngredient> items = inventory.getList();
    inventories.addAll(items.values());


    return inventories;
  }

  /**
   * Updates the TableView to reflect changes in the inventory.
   */
  public static void updateInventoryView() {
    table.setItems(getInventory());
    table.refresh();
  }
}
