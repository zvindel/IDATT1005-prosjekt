package no.ntnu.idatt1002.demo.view;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Node;
import javafx.scene.input.KeyCode;
import javafx.scene.control.Button;
import javafx.scene.layout.HBox;
import no.ntnu.idatt1002.demo.data.Recipe;

/**
 * Represents the top menu bar in the Food Planner application.
 * This class creates the menu bar with navigation buttons to switch between different sections of the application.
 */
public class TopMenuBar {

  /**
   * The main application window to which the top menu bar belongs.
   */
  private MyWindow myWindow;

  /**
   * Constructs a TopMenuBar instance with a reference to the main application window.
   *
   * @param myWindow The main application window to which the top menu bar belongs.
   */
  public TopMenuBar(MyWindow myWindow) {
    this.myWindow = myWindow;
  }

  /**
   * Creates and returns the HBox layout for the top menu bar.
   * This method sets up the menu bar with navigation buttons for Home, Inventory, Shopping List, and Recipes.
   *
   * @return The HBox layout representing the top menu bar.
   */
  public HBox createTopBar() {

    HBox topMenuBar = new HBox(100);

    Button homeButton = createButton("Home", () -> handleButtonClick(MyWindow.homePageWindow, "homePage"));
    Button inventoryButton = createButton("Inventory", () -> handleButtonClick(MyWindow.inventoryWindow, "inventory"));
    //Button weeklyMenuButton = createButton("Weekly Menu", () -> handleButtonClick(MyWindow.weeklyMenuWindow, "weeklyMenu"));
    Button shoppingListButton = createButton("Shopping List", () -> handleButtonClick(MyWindow.shoppingListWindow, "shoppingList"));
    Button recipesButton = createButton("Recipes", () -> handleButtonClick(MyWindow.recipesWindow, "recipes"));

    topMenuBar.getChildren().addAll(homeButton, inventoryButton, shoppingListButton, recipesButton);

    topMenuBar.setAlignment(Pos.CENTER);

    topMenuBar.setStyle("-fx-background-color: #9DC18");
    homeButton.getStyleClass().add("menu-bar-button");

    inventoryButton.getStyleClass().add("menu-bar-button");

    //weeklyMenuButton.getStyleClass().add("menu-bar-button");

    shoppingListButton.getStyleClass().add("menu-bar-button");

    recipesButton.getStyleClass().add("menu-bar-button");

    topMenuBar.setPadding(new Insets(25,15,15,15));

    return topMenuBar;
  }

  /**
   * Creates and returns a button with the specified text and action.
   * This method sets up the button to handle key presses and button clicks with a specified action.
   *
   * @param buttonText The text to display on the button.
   * @param action The action to perform when the button is clicked.
   * @return The created button.
   */
  private static Button createButton(String buttonText, Runnable action) {
    Button button = new Button(buttonText);
    button.setOnKeyPressed(e -> {
      if (e.getCode() == KeyCode.ENTER) {
        button.fire();
        e.consume();
      }
    });
    button.setOnAction(e -> action.run());

    return button;
  }

  /**
   * Handles the action when a navigation button is clicked.
   * This method sets the specified page to visible and hides other sections in the application.
   *
   * @param pageToShow The page to set visible.
   * @param pageToUpdate A string identifier for the page to update (for potential future use).
   */
  private static void handleButtonClick(Node pageToShow, String pageToUpdate) {
    MyWindow.homePageWindow.setVisible(false);
    MyWindow.inventoryWindow.setVisible(false);
    //MyWindow.weeklyMenuWindow.setVisible(false);
    MyWindow.recipesWindow.setVisible(false);
    MyWindow.shoppingListWindow.setVisible(false);

    RecipesPage.setRecipePage();

    pageToShow.setVisible(true);
  }
}
