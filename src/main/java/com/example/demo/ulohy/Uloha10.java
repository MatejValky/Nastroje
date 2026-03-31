package com.example.demo.ulohy;

import javafx.scene.control.Button;
import javafx.scene.control.Slider;
import javafx.scene.control.TextField;

public class Uloha10 {

    private final Slider slider;
    private final TextField tfWidth;
    private final Button targetButton;

    public Uloha10(Slider slider, TextField tfWidth, Button targetButton) {
        this.slider = slider;
        this.tfWidth = tfWidth;
        this.targetButton = targetButton;

        this.slider.setMin(60);
        this.slider.setMax(200);

        double initW = targetButton.getPrefWidth() > 0 ? targetButton.getPrefWidth() : 100;
        this.slider.setValue(initW);
        this.tfWidth.setText(String.format("%.0f", initW));

        this.slider.valueProperty().addListener((obs, o, n) -> {
            double w = n.doubleValue();
            targetButton.setPrefWidth(w);
            tfWidth.setText(String.format("%.0f", w));
        });
    }
}

