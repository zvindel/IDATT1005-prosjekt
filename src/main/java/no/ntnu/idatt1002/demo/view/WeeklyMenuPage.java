package no.ntnu.idatt1002.demo.view;

import javafx.beans.property.ReadOnlyObjectWrapper;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import no.ntnu.idatt1002.demo.data.Ingredient.Ingredient;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.control.TableCell;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.util.Callback;

public class WeeklyMenuPage {

    static TableView table;

    private static final String[] WEEKDAYS = {"Monday", "Tuesday", "Wednesday", "Thursday", "Friday", "Saturday", "Sunday"};

    public static VBox weeklyMenuPage() {

        VBox root = new VBox();

        HBox headerHBox = new HBox();
        headerHBox.setStyle("-fx-background-color: #808080");
        Label label = new Label("Weekly Menu");
        label.setStyle("-fx-font-size: 28; -fx-font-weight: bold");
        headerHBox.getChildren().add(label);
        headerHBox.setAlignment(Pos.CENTER);
        label.setAlignment(Pos.CENTER);

        Button editButton = new Button("Edit");
        editButton.setOnAction(event -> {

        });

        editButton.setAlignment(Pos.TOP_RIGHT);
        headerHBox.getChildren().add(editButton);

        root.getChildren().addAll(headerHBox, tableViewWeeklyMenu(), getWeekDays());
        root.setPadding(new Insets(10,10,10,10));

        return root;
    }

    public static TableView<Ingredient> tableViewWeeklyMenu() {
        TableView<Ingredient> table = new TableView<>();

        TableColumn<Ingredient, String> weekDaysColumn = new TableColumn<>("Week Days");
        weekDaysColumn.setMinWidth(200);
        weekDaysColumn.setCellValueFactory(new PropertyValueFactory<>("weekday"));

        TableColumn<Ingredient, Ingredient> dishColumn = new TableColumn<>("Dish");
        dishColumn.setMinWidth(600);
        dishColumn.setCellValueFactory(cellData -> new ReadOnlyObjectWrapper<>(cellData.getValue()));

        dishColumn.setCellFactory(new Callback<TableColumn<Ingredient, Ingredient>, TableCell<Ingredient, Ingredient>>() {
            @Override
            public TableCell<Ingredient, Ingredient> call(TableColumn<Ingredient, Ingredient> param) {
                return new TableCell<Ingredient, Ingredient>() {
                    @Override
                    protected void updateItem(Ingredient item, boolean empty) {
                        super.updateItem(item, empty);

                        if (item == null || empty) {
                            setGraphic(null);
                        } else {
                            setGraphic(item.getHBox());
                        }
                    }
                };
            }
        });

        ObservableList<Ingredient> ingredientsList = FXCollections.observableArrayList();
        String[] days = {"Monday", "Tuesday", "Wednesday", "Thursday", "Friday", "Saturday", "Sunday"};
        for (String day : days) {
            Ingredient ingredient = new Ingredient("", day, "");
            ingredientsList.add(ingredient);
        }

        table.setItems(ingredientsList);
        table.getColumns().addAll(weekDaysColumn, dishColumn);

        return table;
    }

    public static HBox getWeekDays() {
        HBox weekdaysHBox = new HBox();
        VBox weekdaysVBox = new VBox(10);
        VBox checkBoxVBox = new VBox(10);
        checkBoxVBox.setMinWidth(300);
        checkBoxVBox.setMinHeight(200);
        weekdaysVBox.setMinWidth(100);
        weekdaysVBox.setMinHeight(200);
        weekdaysVBox.setStyle("-fx-background-color: #FFFFFF");
        checkBoxVBox.setStyle("-fx-background-color: #FFFFFF");

        String[] days = {"Monday", "Tuesday", "Wednesday", "Thursday", "Friday", "Saturday", "Sunday"};
        for (int i = 0; i < days.length; i++) {
            Label dayLabel = new Label(days[i]);
            CheckBox dayCheckBox = new CheckBox();
            Label dishLabel = new Label();

            HBox checkBoxHBox = new HBox();
            checkBoxVBox.setStyle("-fx-background-color: #cec9c9");
            checkBoxHBox.getChildren().addAll(dayCheckBox, dishLabel);
            weekdaysVBox.getChildren().add(dayLabel);
            checkBoxVBox.getChildren().add(checkBoxHBox);
        }
        weekdaysHBox.getChildren().addAll(weekdaysVBox, checkBoxVBox);
        return weekdaysHBox;
    }
}