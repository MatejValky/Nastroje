package com.example.demo.ulohy;

import javafx.scene.control.SplitPane;
import javafx.scene.control.TextField;

public class Uloha11 {

    private final SplitPane splitPane;
    private final TextField tfPomer;

    public Uloha11(SplitPane splitPane, TextField tfPomer) {
        this.splitPane = splitPane;
        this.tfPomer = tfPomer;

        this.splitPane.getDividers().get(0).positionProperty().addListener((obs, o, n) -> {
            double p = n.doubleValue();
            tfPomer.setText(String.format("%.2f / %.2f", p, 1 - p));
        });

        double p = this.splitPane.getDividers().get(0).getPosition();
        this.tfPomer.setText(String.format("%.2f / %.2f", p, 1 - p));
    }
}

