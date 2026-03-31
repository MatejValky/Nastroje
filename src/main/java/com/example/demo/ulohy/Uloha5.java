package com.example.demo.ulohy;

import javafx.scene.control.ColorPicker;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;

public class Uloha5 {

    private final Circle circle;
    private final ColorPicker strokePicker;
    private final ColorPicker fillPicker;

    public Uloha5(Circle circle, ColorPicker strokePicker, ColorPicker fillPicker) {
        this.circle = circle;
        this.strokePicker = strokePicker;
        this.fillPicker = fillPicker;

        this.strokePicker.setValue((Color) circle.getStroke());
        this.fillPicker.setValue((Color) circle.getFill());

        this.strokePicker.setOnAction(e -> circle.setStroke(this.strokePicker.getValue()));
        this.fillPicker.setOnAction(e -> circle.setFill(this.fillPicker.getValue()));
    }
}

