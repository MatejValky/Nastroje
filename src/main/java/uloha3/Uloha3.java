package uloha3;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.layout.AnchorPane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.stage.Stage;

public class Uloha3 extends Application {

    @Override
    public void start(Stage stage) {

        AnchorPane root = new AnchorPane();

        Circle circle = new Circle(50);
        circle.setFill(Color.RED);

        AnchorPane.setTopAnchor(circle, 100.0);
        AnchorPane.setLeftAnchor(circle, 200.0);

        root.getChildren().add(circle);

        Scene scene = new Scene(root, 600, 400);
        stage.setTitle("Uloha 3");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
