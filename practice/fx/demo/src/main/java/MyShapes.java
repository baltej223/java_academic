import java.util.Optional;
import java.util.Scanner;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.layout.StackPane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Ellipse;
import javafx.scene.text.Font;
import javafx.scene.text.Text;
import javafx.stage.Stage;

import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.scene.control.ChoiceDialog;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.control.TextInputDialog;
import javafx.scene.layout.StackPane;

import javafx.stage.Modality;

import javafx.event.ActionEvent;
import javafx.event.EventHandler;

import javafx.scene.control.Alert;
import java.util.*;

public class MyShapes extends Application {
  @Override
  public void init() {
    System.out.println("Application Initialized");
  }
  // hello world example
  // @Override
  // public void start(Stage stage) {
  // Text t = new Text("Hello baltej");
  // Button b = new Button("Say hi");
  //
  // HBox root = new HBox(t, b);
  //
  // Scene sc = new Scene(root, 200, 400);
  // stage.setScene(sc);
  // stage.show();
  //
  // }

  // basic creating a window.
  // @Override
  // public void start(Stage stage) {
  // StackPane root = new StackPane();
  // Scene sc = new Scene(root, 400, 400);
  // stage.setTitle("yay");
  // stage.setScene(sc);
  // stage.show();
  // }
  //

  // creating a secondary stage.
  // @Override
  // public void start(Stage stage) {
  //
  // Button b = new Button("Open a new window.");
  // b.setOnAction(e -> {
  // Stage secondaryStage = new Stage();
  // Label label = new Label("This is a secondary window");
  // Scene secondaryScene = new Scene(label, 300, 200);
  // secondaryStage.setTitle("Second Window");
  // secondaryStage.setScene(secondaryScene);
  // secondaryStage.show();
  // });
  //
  // StackPane root = new StackPane(b);
  // Scene sc = new Scene(root, 400, 400);
  // stage.setTitle("yay");
  // stage.setScene(sc);
  // stage.show();
  // }
  //

  // Modality in secondary window
  //
  // @Override
  // public void start(Stage stage) {
  //
  // Button b = new Button("Open a new window.");
  // b.setOnAction(e -> {
  // Stage secondaryStage = new Stage();
  // Label label = new Label("This is a secondary window");
  // Scene secondaryScene = new Scene(label, 300, 200);
  // secondaryStage.setTitle("Second Window");
  // secondaryStage.initModality(Modality.APPLICATION_MODAL);
  // secondaryStage.setScene(secondaryScene);
  // secondaryStage.show();
  // });
  //
  // StackPane root = new StackPane(b);
  // Scene sc = new Scene(root, 400, 400);
  // stage.setTitle("yay");
  // stage.setScene(sc);
  // stage.show();
  // }
  //

  // HBox example
  // @Override
  // public void start(Stage stage) {
  //
  // TextField tf = new TextField("Enter something herre");
  // TextField tf2 = new TextField("Here to.");
  //
  // HBox hb = new HBox(100, tf, tf2);
  // // hb.getChildren().add(tf);
  // // hb.getChildren().add(tf2);
  //
  // StackPane root = new StackPane(hb);
  // Scene sc = new Scene(root, 400, 400);
  // stage.setTitle("yay");
  // stage.setScene(sc);
  // stage.show();
  // }
  //

  // VBox example
  // @Override
  // public void start(Stage stage) {
  //
  // TextField tf = new TextField("Enter something herre");
  // TextField tf2 = new TextField("Here to.");
  //
  // Button b = new Button("Nice");
  //
  // VBox hb = new VBox(60, tf, tf2, b);
  // // hb.getChildren().add(tf);
  // // hb.getChildren().add(tf2);
  // hb.setAlignment(Pos.CENTER);
  //
  // StackPane root = new StackPane(hb);
  // Scene sc = new Scene(root, 400, 400);
  // stage.setTitle("yay");
  // stage.setScene(sc);
  // stage.show();
  // }

  // grid pane exmaple
  // @Override
  // public void start(Stage stage) {
  // Label nameLabel = new Label("Student Name:");
  // TextField nameField = new TextField();
  // Label rollLabel = new Label("Roll Number:");
  // TextField rollField = new TextField();
  // Label deptLabel = new Label("Department:");
  // TextField deptField = new TextField();
  // Button submitButton = new Button("Submit");
  //
  // GridPane grid = new GridPane();
  // grid.setHgap(10);
  // grid.setVgap(15);
  // grid.setPadding(new Insets(20));
  //
  // grid.add(nameLabel, 0, 0);
  // grid.add(nameField, 1, 0);
  // grid.add(rollLabel, 0, 1);
  // grid.add(rollField, 1, 1);
  // grid.add(deptLabel, 0, 2);
  // grid.add(deptField, 1, 2);
  // grid.add(submitButton, 0, 3);
  // Scene scene = new Scene(grid, 450, 250);
  // stage.setTitle("Student Registration");
  // stage.setScene(scene);
  // stage.show();
  // }

  // Border pane
  // @Override
  // public void start(Stage stage) {
  // TextField topl = new TextField("Enter something herre");
  // TextField bottom = new TextField("Here to.");
  //
  // Button bcc = new Button("Hola");
  //
  // BorderPane bp = new BorderPane();
  // bp.setTop(topl);
  // bp.setBottom(bottom);
  // bp.setCenter(bcc);
  //
  // HBox hb = new HBox(400, bp);
  // // hb.getChildren().add(tf);
  // // hb.getChildren().add(tf2);
  //
  // StackPane root = new StackPane(hb);
  // Scene sc = new Scene(root, 400, 400);
  // stage.setTitle("yay");
  // stage.setScene(sc);
  // stage.show();
  // }

  // StackPane
  // @Override
  // public void start(Stage stage) {
  // Label topl = new Label("Enter something herre");
  // Label bottom = new Label("Here to.");
  //
  // StackPane bp = new StackPane(topl, bottom);
  //
  // HBox hb = new HBox(400, bp);
  // // hb.getChildren().add(tf);
  // // hb.getChildren().add(tf2);
  //
  // StackPane root = new StackPane(hb);
  // Scene sc = new Scene(root, 400, 400);
  // stage.setTitle("yay");
  // stage.setScene(sc);
  // stage.show();
  // }

  // Example 1: Handling a button click using an anonymous class
  // @Override
  // public void start(Stage stage) {
  // Button btn = new Button("Click Me");
  // btn.setOnAction(
  // new EventHandler<ActionEvent>() {
  // @Override
  // public void handle(ActionEvent event) {
  // System.out.println("Button Clicked!");
  // }
  // });
  // VBox root = new VBox(btn);
  // Scene scene = new Scene(root, 300, 200);
  // stage.setScene(scene);
  // stage.setTitle("Event Handling");
  // stage.show();
  // }

  // Using defined class .
  // public void openNewWindow(ActionEvent e) {
  // Stage secondaryStage = new Stage();
  // Label label = new Label("This is a secondary window");
  // Scene secondaryScene = new Scene(label, 300, 200);
  // secondaryStage.setTitle("Second Window");
  // secondaryStage.setScene(secondaryScene);
  // secondaryStage.show();
  // }
  //
  // @Override
  // public void start(Stage stage) {
  // Button btn = new Button("Click Me");
  // btn.setOnAction(this::openNewWindow);
  // VBox root = new VBox(btn);
  // Scene scene = new Scene(root, 300, 200);
  // stage.setScene(scene);
  // stage.setTitle("Event Handling");
  // stage.show();
  // }

  // @Override
  // public void start(Stage stage) {
  // TextField tf = new TextField();
  // Label output = new Label("Enter your name");
  // tf.textProperty().addListener(
  // (observable, oldValue, newValue) -> {
  // output.setText("Hello, " + newValue);
  // });
  // VBox root = new VBox(tf, output);
  // Scene scene = new Scene(root, 300, 200);
  // stage.setScene(scene);
  // stage.setTitle("Event Handling");
  // stage.show();
  // }

  // alerts
  // @Override
  // public void start(Stage stage) {
  // Button button = new Button("This button");
  // button.setOnAction(e -> {
  // Alert alert = new Alert(Alert.AlertType.WARNING);
  // alert.setTitle("Registration");
  // alert.setHeaderText("Success");
  // alert.setContentText("Student registered successfully!");
  // alert.showAndWait();
  // });
  // VBox root = new VBox(button);
  // Scene scene = new Scene(root, 300, 200);
  // stage.setScene(scene);
  // stage.setTitle("Event Handling");
  // stage.show();
  // }

  // confirmational alerts.
  // @Override
  // public void start(Stage stage) {
  // Button button = new Button("This button");
  // button.setOnAction(e -> {
  // Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
  // alert.setTitle("Delete Record");
  // alert.setHeaderText("Confirm Deletion");
  // alert.setContentText("Are you sure, record will be deleted?");
  // alert.showAndWait().ifPresent(
  // response -> {
  // if (response == ButtonType.OK) {
  // System.out.println("Record Deleted");
  // } else {
  // System.out.println("Deletion Cancelled");
  // }
  // });
  // });
  // VBox root = new VBox(button);
  // Scene scene = new Scene(root, 300, 200);
  // stage.setScene(scene);
  // stage.setTitle("Event Handling");
  // stage.show();
  // }

  // Dialog
  // @Override
  // public void start(Stage stage) {
  // Button button = new Button("This button");
  // button.setOnAction(e -> {
  // TextInputDialog dialog = new TextInputDialog();
  // dialog.setTitle("User Information");
  // dialog.setHeaderText("Enter Your Name");
  // dialog.setContentText("Name:");
  // Optional<String> result = dialog.showAndWait();
  // result.ifPresent(name -> {
  // System.out.println("Welcome " + name);
  // });
  // });
  // VBox root = new VBox(button);
  // Scene scene = new Scene(root, 300, 200);
  // stage.setScene(scene);
  // stage.setTitle("Event Handling");
  // stage.show();
  // }
  //

  // choice dialog
  // @Override
  // public void start(Stage stage) {
  // Button button = new Button("This button");
  // button.setOnAction(e -> {
  // ChoiceDialog<String> dialog = new ChoiceDialog<>("CSE", Arrays.asList("CSE",
  // "ECE", "ME", "CE"));
  //
  // dialog.setTitle("Department Selection");
  // dialog.setHeaderText("Select Department");
  // dialog.setContentText("Department:");
  // Optional<String> result = dialog.showAndWait();
  // result.ifPresent(dept -> {
  // System.out.println("Selected: " + dept);
  // });
  // });
  // VBox root = new VBox(button);
  // Scene scene = new Scene(root, 300, 200);
  // stage.setScene(scene);
  // stage.setTitle("Event Handling");
  // stage.show();
  // }

  // notifications dialog
  @Override
  public void start(Stage stage) {
    Button button = new Button("This button");
    Label notification = new Label("Record saved successfully!");
    notification.setStyle("-fx-display: none;");
    button.setOnAction(e -> {
      notification.setStyle(
          "-fx-background-color: lightgreen;" +
              "-fx-padding: 10;" +
              "-fx-text-fill: darkgreen;" + "-fx-display: block;");
    });
    VBox root = new VBox(button, notification);
    Scene scene = new Scene(root, 300, 200);
    stage.setScene(scene);
    stage.setTitle("Event Handling");
    stage.show();
  }

  public static void main(String[] args) {
    launch(args);
  }
}
