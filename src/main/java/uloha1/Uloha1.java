package uloha1;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.layout.BorderPane;
import javafx.stage.Stage;

public class Uloha1 extends Application {

    @Override
    public void start(Stage stage) {

        BorderPane root = new BorderPane();

        Label label = new Label("Uloha 1 - BorderPane");
        root.setCenter(label);

        Scene scene = new Scene(root, 1000, 600);
        stage.setTitle("Uloha 1");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
