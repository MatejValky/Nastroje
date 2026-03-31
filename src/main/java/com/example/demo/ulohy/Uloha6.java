package com.example.demo.ulohy;

import javafx.scene.control.Button;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.layout.BorderPane;

public class Uloha6 {

    private final BorderPane borderPaneAhoj;
    private final TextField tfMeno;
    private final PasswordField pfHeslo;
    private final Button btnSkryt;
    private boolean visible = true;

    public Uloha6(BorderPane borderPaneAhoj, TextField tfMeno, PasswordField pfHeslo, Button btnSkryt) {
        this.borderPaneAhoj = borderPaneAhoj;
        this.tfMeno = tfMeno;
        this.pfHeslo = pfHeslo;
        this.btnSkryt = btnSkryt;
    }

    public void toggle() {
        String meno = tfMeno.getText();
        String heslo = pfHeslo.getText();

        if ("admin".equals(meno) && "password".equals(heslo)) {
            visible = !visible;
            borderPaneAhoj.setVisible(visible);
            borderPaneAhoj.setManaged(visible);
            btnSkryt.setText(visible ? "Skryť" : "Odkryť");
        }
        tfMeno.clear();
        pfHeslo.clear();
    }
}

