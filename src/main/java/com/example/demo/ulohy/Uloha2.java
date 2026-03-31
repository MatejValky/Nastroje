package com.example.demo.ulohy;

import javafx.scene.control.Label;
import javafx.scene.text.Font;

public class Uloha2 {

    private final Label lblAhoj;
    private double fontSize;

    public Uloha2(Label lblAhoj, double initialSize) {
        this.lblAhoj = lblAhoj;
        this.fontSize = initialSize;
        this.lblAhoj.setFont(Font.font(fontSize));
    }

    public void zvacsit() {
        fontSize += 2;
        lblAhoj.setFont(Font.font(fontSize));
    }

    public void zmensit() {
        fontSize = Math.max(6, fontSize - 2);
        lblAhoj.setFont(Font.font(fontSize));
    }
}