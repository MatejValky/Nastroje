package com.example.demo.ulohy;

import javafx.scene.shape.Circle;

public class Uloha3 {

    private final Circle circle;
    private final double step;

    public Uloha3(Circle circle, double step) {
        this.circle = circle;
        this.step = step;
    }

    public void dolava() {
        circle.setCenterX(circle.getCenterX() - step);
    }

    public void doprava() {
        circle.setCenterX(circle.getCenterX() + step);
    }
}

