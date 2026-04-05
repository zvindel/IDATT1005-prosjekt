package no.ntnu.idatt1002.demo.view;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.*;
import javafx.stage.Stage;
import no.ntnu.idatt1002.demo.data.Recipe;
import no.ntnu.idatt1002.demo.database.DBOperations;

import java.nio.Buffer;

/**
 * Provides a user interface for the home page of the food planner application,
 * featuring a random dish panel and a shopping list/welcome message panel.
 */
public class HomePage {

  /**
   * Constructs the main layout of the home page, combining the dish panel and shopping list panel.
   *
   * @return An HBox containing all elements for the home page.
   */
  public static HBox homePage() {

    VBox dishPanelVBox = dishPanel();
    VBox shoppingListPanelVBox = shoppingListPanel();
    HBox hBox = new HBox();
    hBox.getChildren().addAll(shoppingListPanelVBox, dishPanelVBox);

    hBox.setAlignment(Pos.CENTER);

    return hBox;
  }

  /**
   * Creates a panel that displays a random dish from the recipe register.
   * If no recipes are available, it displays a message to encourage adding recipes.
   *
   * @return A VBox containing the random dish panel.
   */
  private static VBox dishPanel() {
    VBox dishPanel = new VBox();
    dishPanel.getStyleClass().add("rounded-all-corners");
    dishPanel.getStyleClass().add("dropshadow");

    HBox headlinePanel = new HBox(); // Create a panel for the headline
    headlinePanel.getStyleClass().add("main-menu-header-box");
    headlinePanel.getStyleClass().add("rounded-top-corners");

    Label dishLabel = new Label("Today's random dish");
    dishLabel.getStyleClass().add("header-label");

    headlinePanel.getChildren().add(dishLabel); // Add the headline to the headlinePanel
    dishPanel.getChildren().add(headlinePanel); // Add headlinePanel to the top of dishPanel

    VBox innerPanel = new VBox(); // Create inner panel
    innerPanel.getStyleClass().add("rounded-bottom-corners");
    innerPanel.getStyleClass().add("innershadow");
    //innerPanel.setStyle("-fx-background-color: #F0FFF0");
    innerPanel.setStyle("-fx-background-color: #E7EBF5");
    innerPanel.setMinHeight(515);
    innerPanel.setMaxHeight(515);
    innerPanel.setMinWidth(460);
    innerPanel.setMaxWidth(460);
    innerPanel.setPadding(new Insets(10));

    Recipe randomDish = DBOperations.recipeRegister.getRandomRecipe();

    if (randomDish == null) {
      Label noRecipeLabel = new Label("No recipes in the register. \n"
          + "Feel free to add your own in the \n"
          + "'Recipes' tab!");
      noRecipeLabel.setStyle("-fx-font-size: 24; -fx-font-family: 'Anaheim'");
      innerPanel.getChildren().add(noRecipeLabel); // Add noRecipeLabel to the center of innerPanel
      dishPanel.getChildren().add(innerPanel); // Add innerPanel to the center of dishPanel

      dishPanel.setPadding(new Insets(20)); // Add padding to the dishPanel

      headlinePanel.setAlignment(Pos.CENTER);

      return dishPanel;
    } else {
      Label dishNameLabel = new Label("Todays random dish: "
          + randomDish + "! \n"
          + "Check out more recipes in the recipe \n"
          + "register, or feel free to add your own!");
      dishNameLabel.setStyle("-fx-font-size: 24; -fx-font-family: 'Anaheim'");
      innerPanel.getChildren().add(dishNameLabel); // Add dish name to the center of innerPanel

      dishPanel.getChildren().add(innerPanel); // Add innerPanel to the center of dishPanel

      dishPanel.setPadding(new Insets(20)); // Add padding to the dishPanel

      headlinePanel.setAlignment(Pos.CENTER);
      dishNameLabel.setAlignment(Pos.CENTER);

      return dishPanel;
    }
  }

  /**
   * Creates a panel for displaying a welcome message and possibly a shopping list.
   * Initially, it contains a welcoming introduction and instructions on how to use the application.
   *
   * @return A VBox containing the shopping list/welcome message panel.
   */
  private static VBox shoppingListPanel() {
    // Shopping list panel
    VBox shoppingListPanel = new VBox();
    shoppingListPanel.getStyleClass().add("rounded-corners");
    shoppingListPanel.getStyleClass().add("dropshadow");

    HBox shoppingHeadlinePanel = new HBox(); // Create a panel for the headline
    shoppingHeadlinePanel.getStyleClass().add("main-menu-header-box");
    shoppingHeadlinePanel.getStyleClass().add("rounded-top-corners");

    Label shoppingLabel = new Label("Food planner app");
    shoppingLabel.getStyleClass().add("header-label");

    shoppingHeadlinePanel.getChildren().add(shoppingLabel); // Add the headline to the shoppingHeadlinePanel
    shoppingListPanel.getChildren().add(shoppingHeadlinePanel); // Add shoppingHeadlinePanel to the top of shoppingListPanel

    VBox shoppingInnerPanel = new VBox(5); // Create inner panel with VBox layout
    shoppingInnerPanel.getStyleClass().add("rounded-bottom-corners");
    shoppingInnerPanel.getStyleClass().add("innershadow");
    //shoppingInnerPanel.setStyle("-fx-background-color: #F0FFF0");
    shoppingInnerPanel.setStyle("-fx-background-color: #E7EBF5");
    shoppingInnerPanel.setMinHeight(515);
    shoppingInnerPanel.setMinWidth(460);
    shoppingInnerPanel.setPadding(new Insets(10));

    // Adding multiple ingredients
    //String[] ingredients = {"Milk", "Eggs", "Flour", "Tomatoes", "Onions", "Garlic", "Ground Beef", "Parmesan Cheese"};
    //for (String ingredient : ingredients) {
    //  Label ingredientLabel = new Label(ingredient);
    //  ingredientLabel.setStyle("-fx-font-size: 15; -fx-font-weight: bold"); // Set font size to 10 and make it bold
    //  shoppingInnerPanel.getChildren().add(ingredientLabel); // Add ingredient to the shoppingInnerPanel
    //}

    Label introLabel = new Label("Welcome to the food planner app! \n"
        + "Here you can plan and save your meals, \n"
        + "create shopping lists, and more. \n"
        + "Feel free to explore the app!");
    introLabel.setStyle("-fx-font-size: 24; -fx-font-family: 'Anaheim'");
    shoppingInnerPanel.getChildren().add(introLabel);

    shoppingListPanel.getChildren().add(shoppingInnerPanel); // Add shoppingInnerPanel to the center of shoppingListPanel

    shoppingListPanel.setPadding(new Insets(20)); // Add padding to the shoppingListPanel

    shoppingHeadlinePanel.setAlignment(Pos.CENTER);
    shoppingLabel.setAlignment(Pos.CENTER);

    return shoppingListPanel;
  }
}
