package com.example.demo.ulohy;

import javafx.scene.paint.Color;
import javafx.scene.paint.CycleMethod;
import javafx.scene.paint.LinearGradient;
import javafx.scene.paint.Stop;
import javafx.scene.shape.Rectangle;

public class Uloha4 {

    private final Rectangle rect;

    public Uloha4(Rectangle rect) {
        this.rect = rect;
    }

    public void nastavDuha() {
        rect.setFill(new LinearGradient(
                0, 0, 0, 1,
                true,
                CycleMethod.NO_CYCLE,
                new Stop(0, Color.RED),
                new Stop(1, Color.YELLOW)
        ));
    }
}

