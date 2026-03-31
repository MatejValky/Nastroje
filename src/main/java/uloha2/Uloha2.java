package uloha2;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.layout.BorderPane;
import javafx.stage.Stage;

public class Uloha2 extends Application {

    @Override
    public void start(Stage stage) {

        BorderPane root = new BorderPane();

        Label label = new Label("Uloha 2 - Stylovanie textu");
        label.setStyle("-fx-font-size: 30px;");

        root.setCenter(label);

        Scene scene = new Scene(root, 800, 500);
        stage.setTitle("Uloha 2");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
