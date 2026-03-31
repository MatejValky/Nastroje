package com.example.demo.ulohy;

import javafx.scene.control.ComboBox;
import javafx.scene.layout.BorderPane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.shape.Rectangle;

public class Uloha13 {

    private final BorderPane shapePane;
    private final ComboBox<String> cbShapes;

    public Uloha13(BorderPane shapePane, ComboBox<String> cbShapes) {
        this.shapePane = shapePane;
        this.cbShapes = cbShapes;

        this.cbShapes.getItems().addAll("Circle", "Rectangle");
        this.cbShapes.getSelectionModel().selectFirst();
        this.cbShapes.setOnAction(e -> updateShape());
        updateShape();
    }

    private void updateShape() {
        String value = cbShapes.getSelectionModel().getSelectedItem();
        if (value == null) {
            shapePane.setCenter(null);
            return;
        }
        switch (value) {
            case "Circle" -> shapePane.setCenter(new Circle(50, Color.CORNFLOWERBLUE));
            case "Rectangle" -> shapePane.setCenter(new Rectangle(100, 60, Color.LIGHTGREEN));
            default -> shapePane.setCenter(null);
        }
    }
}

