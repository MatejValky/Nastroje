package com.example.demo.ulohy;

import javafx.scene.control.CheckMenuItem;
import javafx.scene.layout.AnchorPane;

public class Uloha9 {

    private final AnchorPane duhaPane;
    private final AnchorPane kruhPane;
    private final CheckMenuItem miDuha;
    private final CheckMenuItem miKruh;

    public Uloha9(AnchorPane duhaPane, AnchorPane kruhPane,
                  CheckMenuItem miDuha, CheckMenuItem miKruh) {
        this.duhaPane = duhaPane;
        this.kruhPane = kruhPane;
        this.miDuha = miDuha;
        this.miKruh = miKruh;
    }

    public void toggleDuha() {
        boolean show = miDuha.isSelected();
        duhaPane.setVisible(show);
        duhaPane.setManaged(show);
    }

    public void toggleKruh() {
        boolean show = miKruh.isSelected();
        kruhPane.setVisible(show);
        kruhPane.setManaged(show);
    }
}

