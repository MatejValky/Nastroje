package com.example.demo.ulohy;

import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.stage.FileChooser;
import javafx.stage.Stage;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;

public class Uloha12 {

    private final ImageView imageView;
    private final Stage stage;

    public Uloha12(ImageView imageView, Stage stage) {
        this.imageView = imageView;
        this.stage = stage;
    }

    public void openImage() {
        FileChooser fileChooser = new FileChooser();
        fileChooser.setTitle("Vyber obrázok");
        fileChooser.getExtensionFilters().addAll(
                new FileChooser.ExtensionFilter("Obrázky", "*.png", "*.jpg", "*.jpeg", "*.gif")
        );

        File file = fileChooser.showOpenDialog(stage);
        if (file != null) {
            try (FileInputStream fis = new FileInputStream(file)) {
                Image img = new Image(fis);
                imageView.setImage(img);
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }
}

