package com.example.demo;

import com.example.demo.ulohy.*;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.*;
import javafx.scene.image.ImageView;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.BorderPane;
import javafx.scene.shape.Circle;
import javafx.scene.shape.Rectangle;
import javafx.scene.control.SplitPane;
import javafx.stage.Stage;

import java.net.URL;
import java.util.ResourceBundle;

public class HelloController implements Initializable {

    // Úloha 2
    @FXML
    private BorderPane borderPaneAhoj;
    @FXML
    private Label lblAhoj;

    // Úloha 3
    @FXML
    private AnchorPane moveCirclePane;
    @FXML
    private Circle circleMove;

    // Úloha 4
    @FXML
    private AnchorPane duhaPane;
    @FXML
    private Rectangle rectDuha;

    // Úloha 5
    @FXML
    private AnchorPane kruhPane;
    @FXML
    private Circle circleFarba;
    @FXML
    private ColorPicker cpStroke;
    @FXML
    private ColorPicker cpFill;

    // Úloha 6
    @FXML
    private AnchorPane loginPane;
    @FXML
    private TextField tfMeno;
    @FXML
    private PasswordField pfHeslo;
    @FXML
    private Button btnSkryt;

    // Úloha 7
    @FXML
    private AnchorPane vystrelPane;

    // Úloha 9
    @FXML
    private AnchorPane sliderPane;
    @FXML
    private CheckMenuItem miDuha;
    @FXML
    private CheckMenuItem miKruh;

    // Úloha 10
    @FXML
    private Slider sliderTlacitko;
    @FXML
    private TextField tfSirkaButton;

    // Úloha 11
    @FXML
    private SplitPane splitPane;
    @FXML
    private TextField tfPomer;

    // Úloha 12
    @FXML
    private ImageView imageView;

    // Úloha 13
    @FXML
    private BorderPane shapePane;
    @FXML
    private ComboBox<String> cbShapes;

    // helper objekty pre jednotlivé úlohy
    private Uloha2 u2;
    private Uloha3 u3;
    private Uloha4 u4;
    private Uloha5 u5;
    private Uloha6 u6;
    private Uloha7 u7;
    private Uloha9 u9;
    private Uloha10 u10;
    private Uloha11 u11;
    private Uloha12 u12;
    private Uloha13 u13;

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        // vytvor helpery pre úlohy
        if (lblAhoj != null) {
            u2 = new Uloha2(lblAhoj, 20);
        }
        if (circleMove != null) {
            u3 = new Uloha3(circleMove, 10);
        }
        if (rectDuha != null) {
            u4 = new Uloha4(rectDuha);
        }
        if (circleFarba != null && cpStroke != null && cpFill != null) {
            u5 = new Uloha5(circleFarba, cpStroke, cpFill);
        }
        if (borderPaneAhoj != null && tfMeno != null && pfHeslo != null && btnSkryt != null) {
            u6 = new Uloha6(borderPaneAhoj, tfMeno, pfHeslo, btnSkryt);
        }
        if (vystrelPane != null) {
            u7 = new Uloha7(vystrelPane);
        }
        if (duhaPane != null && kruhPane != null && miDuha != null && miKruh != null) {
            u9 = new Uloha9(duhaPane, kruhPane, miDuha, miKruh);
        }
        if (sliderTlacitko != null && tfSirkaButton != null && btnSkryt != null) {
            u10 = new Uloha10(sliderTlacitko, tfSirkaButton, btnSkryt);
        }
        if (splitPane != null && tfPomer != null) {
            u11 = new Uloha11(splitPane, tfPomer);
        }
        if (shapePane != null && cbShapes != null) {
            u13 = new Uloha13(shapePane, cbShapes);
        }
    }

    // Úloha 2
    @FXML
    private void onZvacsitClick() {
        if (u2 != null) u2.zvacsit();
    }

    @FXML
    private void onZmensitClick() {
        if (u2 != null) u2.zmensit();
    }

    // Úloha 3
    @FXML
    private void onDolavaClick() {
        if (u3 != null) u3.dolava();
    }

    @FXML
    private void onDopravaClick() {
        if (u3 != null) u3.doprava();
    }

    // Úloha 4
    @FXML
    private void onDuhaClick() {
        if (u4 != null) u4.nastavDuha();
    }

    // Úloha 6
    @FXML
    private void onSkrytOdkrytClick() {
        if (u6 != null) u6.toggle();
    }

    // Úloha 7
    @FXML
    private void onVystrelClick() {
        if (u7 != null) u7.vystrel();
    }

    // Úloha 9 - Panel menu toggle
    @FXML
    private void onToggleDuha() {
        if (u9 != null) u9.toggleDuha();
    }

    @FXML
    private void onToggleKruh() {
        if (u9 != null) u9.toggleKruh();
    }

    // Úloha 12 - otvorenie obrázka
    @FXML
    private void openImage() {
        if (u12 == null) {
            u12 = new Uloha12(imageView, getCurrentStage());
        }
        u12.openImage();
    }

    // Úloha 14 - zobrazenie návodu v novom okne
    @FXML
    private void openNavod() {
        new Uloha14(getCurrentStage()).openNavod();
    }

    private Stage getCurrentStage() {
        return (Stage) borderPaneAhoj.getScene().getWindow();
    }
}
