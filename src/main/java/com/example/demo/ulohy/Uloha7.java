package com.example.demo.ulohy;

import javafx.animation.KeyFrame;
import javafx.animation.KeyValue;
import javafx.animation.Timeline;
import javafx.scene.layout.AnchorPane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import javafx.util.Duration;

public class Uloha7 {

    private final AnchorPane pane;

    public Uloha7(AnchorPane pane) {
        this.pane = pane;
    }

    public void vystrel() {
        Rectangle strela = new Rectangle(10, 4, Color.BLACK);
        strela.setY(pane.getHeight() / 2);
        strela.setX(0);
        pane.getChildren().add(strela);

        double endX = pane.getWidth();

        Timeline timeline = new Timeline(
                new KeyFrame(Duration.ZERO, new KeyValue(strela.xProperty(), 0)),
                new KeyFrame(Duration.seconds(1.5), new KeyValue(strela.xProperty(), endX))
        );
        timeline.setOnFinished(e -> pane.getChildren().remove(strela));
        timeline.play();
    }
}

