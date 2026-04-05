package no.ntnu.idatt1002.demo.view;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.layout.*;
import javafx.stage.Stage;
import javafx.scene.text.Font;
import no.ntnu.idatt1002.demo.database.DBOperations;

/**
 * The main window for the Food Planner application!
 *
 * This class sets up the main JavaFX stage and scene, initializes the
 * layout of the application, and provides the main entry point for
 * launching the application. It also manages the different panes and
 * handles switching between them.
 */
public class MyWindow extends Application {

  /**
   * Path to the application's CSS stylesheet.
   */
  private final String STYLESHEET = "/stylesheet/stylesheet.css";

  /**
   * StackPane for the home page window.
   */
  protected static StackPane homePageWindow = new StackPane();

  /**
   * StackPane for the inventory window.
   */
  protected static StackPane inventoryWindow = new StackPane();


  /**
   * StackPane for the shopping list window.
   */
  protected static StackPane shoppingListWindow = new StackPane();

  /**
   * StackPane for the recipes window.
   */
  protected static StackPane recipesWindow = new StackPane();

  /**
   * The main scene for the application.
   */
  private Scene scene;

  /**
   * The primary stage for the application.
   */
  private Stage primaryStage;

  /**
   * The root layout for the application's scene.
   */
  static BorderPane root = new BorderPane();

  /**
   * Default constructor for the MyWindow class.
   */
  public MyWindow() {

  }

  /**
   * Initializes the primary stage and sets up the scene,
   * stylesheet, and event handlers.
   *
   * @param primaryStage the primary stage for the application
   */
  @Override
  public void start(Stage primaryStage) {
    this.primaryStage = primaryStage;

    setup();

    scene = new Scene(root, 1000, 800);
    scene.getStylesheets().add(STYLESHEET);

    primaryStage.setTitle("Food Planner Application");
    primaryStage.setScene(scene);
    primaryStage.setMaximized(true);
    primaryStage.show();

    primaryStage.setOnCloseRequest(e -> {
      e.consume();
      closeProgram();
    });
  }

  /**
   * Sets up the main elements and layout for the application.
   * This method loads fonts, initializes content for different sections, and configures the UI.
   */
  public void setup() {
    try {
      Font.loadFont(getClass().getResourceAsStream("/Font/anaheim/Anaheim-Regular.ttf"), 12);
    } catch (Exception e) {
      System.out.println("Font loading failed: " + e.getMessage());
    }

    homePageWindow.getChildren().add(HomePage.homePage());
    homePageWindow.getStylesheets().add(STYLESHEET);

    inventoryWindow.getChildren().add(InventoryPage.inventoryPage());
    inventoryWindow.getStylesheets().add(STYLESHEET);

    //weeklyMenuWindow.getChildren().add(WeeklyMenuPage.weeklyMenuPage());
    //weeklyMenuWindow.getStylesheets().add(STYLESHEET);

    recipesWindow.getChildren().add(RecipesPage.recipesPage());
    recipesWindow.getStylesheets().add(STYLESHEET);

    shoppingListWindow.getChildren().add(ShoppingListPage.shoppingListPage());
    shoppingListWindow.getStylesheets().add(STYLESHEET);


    homePageWindow.setVisible(true);
    inventoryWindow.setVisible(false);
    //weeklyMenuWindow.setVisible(false);
    recipesWindow.setVisible(false);
    shoppingListWindow.setVisible(false);

    StackPane stackPane = new StackPane();

    stackPane.getChildren().addAll(homePageWindow, inventoryWindow, recipesWindow, shoppingListWindow);

    TopMenuBar topMenuBar = new TopMenuBar(this);
    root.setTop(topMenuBar.createTopBar());
    root.setCenter(stackPane);
  }

  /**
   * Handles the closing of the application.
   * This method attempts to save data to the database and then closes the primary stage.
   */
  private void closeProgram() {
    try {
      DBOperations.pushDataToDatabase();
      System.out.println("Data saved to database");
    } catch (Exception e) {
      System.out.println("Error saving data to database: " + e.getMessage());
    }
    primaryStage.close();
  }

  /**
   * Main entry point for the application.
   * This method launches the JavaFX application.
   *
   * @param args Command-line arguments passed during application launch.
   */
  public static void main(String[] args) {
    launch(args);
  }
}
