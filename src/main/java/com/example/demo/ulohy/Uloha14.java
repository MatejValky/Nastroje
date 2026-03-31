package com.example.demo.ulohy;

import javafx.scene.Scene;
import javafx.scene.control.TextArea;
import javafx.stage.Modality;
import javafx.stage.Stage;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
public class Uloha14 {

    private final Stage owner;

    public Uloha14(Stage owner) {
        this.owner = owner;
    }

    public void openNavod() {
        Stage stage = new Stage();
        stage.initOwner(owner);
        stage.initModality(Modality.APPLICATION_MODAL);
        stage.setTitle("Návod");

        TextArea area = new TextArea();
        area.setEditable(false);

        String text = loadNavodText();
        area.setText(text);

        Scene scene = new Scene(area, 600, 400);
        stage.setScene(scene);
        stage.showAndWait();
    }

    private String loadNavodText() {
        // 1) Skúsiť z resources (súbor v JAR / vedľa tried)
        try (var is = Uloha14.class.getResourceAsStream("/navod.txt")) {
            if (is != null) {
                try (BufferedReader r = new BufferedReader(new InputStreamReader(is, StandardCharsets.UTF_8))) {
                    StringBuilder sb = new StringBuilder();
                    String line;
                    while ((line = r.readLine()) != null) {
                        sb.append(line).append("\n");
                    }
                    return sb.toString();
                }
            }
        } catch (IOException e) {
            // fallback na súbor
        }
        // 2) Fallback: súbor navod.txt v aktuálnom priečinku
        File navod = new File("navod.txt");
        if (navod.exists()) {
            try (BufferedReader reader = new BufferedReader(new FileReader(navod, StandardCharsets.UTF_8))) {
                StringBuilder sb = new StringBuilder();
                String line;
                while ((line = reader.readLine()) != null) {
                    sb.append(line).append(System.lineSeparator());
                }
                return sb.toString();
            } catch (IOException e) {
                return "Chyba pri čítaní súboru návod.txt";
            }
        }
        return "Súbor návod.txt sa nenašiel (ani v resources, ani v pracovnom priečinku).";
    }
}

