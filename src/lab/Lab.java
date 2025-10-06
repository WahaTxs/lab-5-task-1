/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package lab;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.RadioButton;
import javafx.scene.control.ToggleGroup;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

/**
 *
 * @author 2472608
 */
public class Lab extends Application{

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage stage){
          BorderPane root = new BorderPane();
        GridPane grid = new GridPane();
        ListView<String> foodList = new ListView<>();
        Label selectLabel = new Label("Select Bag Style: ");
        foodList.setPrefSize(220, 150);
        foodList.getItems().addAll("Full Decorative", "Beaded", " Pirate Design", "Fringed", "Leather", "Plain");
        grid.add(foodList, 1, 5);
        grid.add(selectLabel, 0, 5);
        ComboBox<Integer> comboBox = new ComboBox<>();
        comboBox.getItems().addAll(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);
        grid.add(comboBox, 3, 5);
        Label selectLabel2 = new Label("Select Quantity: ");
        Label selectedNameLabel = new Label();
        grid.add(selectLabel2, 2, 5);
        Button orderButton = new Button("Place Order");
        Button clearButton = new Button("Clear Order");
        grid.add(orderButton, 2, 8);
        grid.add(clearButton, 3, 8);

        RadioButton smallBtn = new RadioButton("Small");
        RadioButton mediumBtn = new RadioButton("Medium");
        RadioButton largeBtn = new RadioButton("Large");

        // Group them so only one can be selected at a time
        ToggleGroup sizeGroup = new ToggleGroup();
        smallBtn.setToggleGroup(sizeGroup);
        mediumBtn.setToggleGroup(sizeGroup);
        largeBtn.setToggleGroup(sizeGroup);

        // Optional: set a default selection
        mediumBtn.setSelected(true);

        // Label to display selected size
        Label selectedSizeLabel = new Label("Selected Size: Medium");

        // Listen for changes
        sizeGroup.selectedToggleProperty().addListener((obs, oldToggle, newToggle) -> {
            if (newToggle != null) {
                RadioButton selected = (RadioButton) newToggle;
                selectedSizeLabel.setText("Selected Size: " + selected.getText());
            }
        });
        VBox radioBox = new VBox(5);  // 5 px spacing between buttons
        radioBox.getChildren().addAll(smallBtn, mediumBtn, largeBtn);
        grid.add(new Label("Select Size:"), 4, 2);           // Column 0, Row 0
        grid.add(radioBox, 4, 3);
        Label orderMessageLabel = new Label();
        Label resultLabel = new Label();  // This will show the order result
        grid.add(resultLabel, 1, 9, 3, 1);

        orderButton.setOnAction(e -> {
            String selectedBagString = foodList.getSelectionModel().getSelectedItem();
            Integer quantity = comboBox.getValue();
            RadioButton selectedSize = (RadioButton) sizeGroup.getSelectedToggle();
            if (selectedBagString == null || quantity == null || selectedSize == null) {
                resultLabel.setText("Please select a bag style, quantity, and size.");
            } else {
                String size = selectedSize.getText();
                String bagText = quantity > 1 ? "Bags" : "Bag";
                String message = String.format("You ordered " + quantity + " " + selectedSize.getText() + " " + selectedBagString + " " + bagText + ".");

                resultLabel.setText(message);
            }
        });
        clearButton.setOnAction(e -> {
            foodList.getSelectionModel().clearSelection();
            comboBox.getSelectionModel().clearSelection();
            sizeGroup.selectToggle(null);  // unselect radio buttons
            selectedSizeLabel.setText("Selected Size: ");
            resultLabel.setText("");
        });

        VBox vb = new VBox(grid);
        root.setCenter(vb);
        root.setBottom(orderMessageLabel);

        Scene scene = new Scene(root, 920, 480);
        stage.setScene(scene);
        stage.show();


        
    }
       

       
    
}
