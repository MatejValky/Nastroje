package nastroje;

import javafx.application.Application;
import javafx.beans.property.ReadOnlyStringWrapper;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;
import javafx.stage.FileChooser;
import javafx.stage.Stage;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Locale;

public class OrchesterNastrojeApp extends Application {

    private final ObservableList<Nastroj> nastroje = FXCollections.observableArrayList();

    private TableView<Nastroj> table;
    private ComboBox<String> cbTyp;
    private TextField tfDruh;
    private TextField tfCena;
    private TextField tfZvuk;
    private TextField tfPocet;
    private TextField tfDetail;
    private Label lblDetail;
    private TextArea taVystup;

    @Override
    public void start(Stage stage) {
        table = createTable();
        VBox rightPanel = createEditor(stage);

        BorderPane root = new BorderPane();
        root.setPadding(new Insets(12));
        root.setCenter(table);
        root.setRight(rightPanel);

        Scene scene = new Scene(root, 1200, 720);
        stage.setTitle("Orchester - Strunové a Rytmické nástroje");
        stage.setScene(scene);
        stage.show();
    }

    private TableView<Nastroj> createTable() {
        TableView<Nastroj> tv = new TableView<>(nastroje);
        tv.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);

        TableColumn<Nastroj, String> cTyp = new TableColumn<>("Typ");
        cTyp.setCellValueFactory(cd -> new ReadOnlyStringWrapper(cd.getValue().typ()));

        TableColumn<Nastroj, String> cDruh = new TableColumn<>("Druh");
        cDruh.setCellValueFactory(cd -> new ReadOnlyStringWrapper(cd.getValue().getDruh()));

        TableColumn<Nastroj, String> cCena = new TableColumn<>("Cena");
        cCena.setCellValueFactory(cd -> new ReadOnlyStringWrapper(String.format(Locale.US, "%.2f", cd.getValue().getCena())));

        TableColumn<Nastroj, String> cZvuk = new TableColumn<>("Zvuk");
        cZvuk.setCellValueFactory(cd -> new ReadOnlyStringWrapper(cd.getValue().getZvuk()));

        TableColumn<Nastroj, String> cPocet = new TableColumn<>("Počet");
        cPocet.setCellValueFactory(cd -> new ReadOnlyStringWrapper(String.valueOf(cd.getValue().getPocet())));

        TableColumn<Nastroj, String> cDetail = new TableColumn<>("Detail");
        cDetail.setCellValueFactory(cd -> new ReadOnlyStringWrapper(cd.getValue().detailText()));

        tv.getColumns().add(cTyp);
        tv.getColumns().add(cDruh);
        tv.getColumns().add(cCena);
        tv.getColumns().add(cZvuk);
        tv.getColumns().add(cPocet);
        tv.getColumns().add(cDetail);
        tv.getSelectionModel().selectedItemProperty().addListener((obs, oldV, selected) -> {
            if (selected != null) {
                fillForm(selected);
            }
        });
        return tv;
    }

    private VBox createEditor(Stage stage) {
        cbTyp = new ComboBox<>();
        cbTyp.getItems().addAll("Strunovy", "Rytmicky");
        cbTyp.setValue("Strunovy");

        tfDruh = new TextField();
        tfCena = new TextField();
        tfZvuk = new TextField();
        tfPocet = new TextField();
        tfDetail = new TextField();
        lblDetail = new Label("Počet strún");

        cbTyp.valueProperty().addListener((obs, oldV, newV) -> updateDetailLabel());

        GridPane form = new GridPane();
        form.setHgap(8);
        form.setVgap(8);

        form.addRow(0, new Label("Typ"), cbTyp);
        form.addRow(1, new Label("Druh"), tfDruh);
        form.addRow(2, new Label("Cena"), tfCena);
        form.addRow(3, new Label("Zvuk"), tfZvuk);
        form.addRow(4, new Label("Počet"), tfPocet);
        form.addRow(5, lblDetail, tfDetail);

        Button btnPridaj = new Button("Pridať");
        btnPridaj.setOnAction(e -> pridajNastroj());

        Button btnUprav = new Button("Upraviť");
        btnUprav.setOnAction(e -> upravVybranyNastroj());

        Button btnZmaz = new Button("Zmazať");
        btnZmaz.setOnAction(e -> {
            Nastroj selected = table.getSelectionModel().getSelectedItem();
            if (selected != null) {
                nastroje.remove(selected);
                clearForm();
            }
        });

        Button btnNacitaj = new Button("Načítať zo súboru");
        btnNacitaj.setOnAction(e -> nacitajZoSuboru(stage));

        Button btnUloz = new Button("Uložiť do súboru");
        btnUloz.setOnAction(e -> ulozDoSuboru(stage));

        Button btnVypisSklad = new Button("Výpis skladu");
        btnVypisSklad.setOnAction(e -> vypisSklad());

        Button btnCenaSkladu = new Button("Cena skladu");
        btnCenaSkladu.setOnAction(e -> cenaSkladu());

        Button btnSkladHraj = new Button("Sklad hraj");
        btnSkladHraj.setOnAction(e -> skladHraj());

        HBox crud = new HBox(8, btnPridaj, btnUprav, btnZmaz);
        HBox subory = new HBox(8, btnNacitaj, btnUloz);
        HBox akcie = new HBox(8, btnVypisSklad, btnCenaSkladu, btnSkladHraj);

        taVystup = new TextArea();
        taVystup.setEditable(false);
        taVystup.setPromptText("Tu sa zobrazia výsledky grafických úloh...");
        VBox.setVgrow(taVystup, Priority.ALWAYS);

        VBox panel = new VBox(10, form, crud, subory, akcie, new Label("Výstup"), taVystup);
        panel.setPadding(new Insets(0, 0, 0, 12));
        panel.setPrefWidth(480);
        return panel;
    }

    private void updateDetailLabel() {
        if ("Rytmicky".equals(cbTyp.getValue())) {
            lblDetail.setText("Počet zvukov");
        } else {
            lblDetail.setText("Počet strún");
        }
    }

    private void fillForm(Nastroj n) {
        if (n instanceof RytmickyNastroj r) {
            cbTyp.setValue("Rytmicky");
            tfDetail.setText(String.valueOf(r.getPocetZvukov()));
        } else if (n instanceof StrunovyNastroj s) {
            cbTyp.setValue("Strunovy");
            tfDetail.setText(String.valueOf(s.getPocetStrun()));
        }
        tfDruh.setText(n.getDruh());
        tfCena.setText(String.valueOf(n.getCena()));
        tfZvuk.setText(n.getZvuk());
        tfPocet.setText(String.valueOf(n.getPocet()));
        updateDetailLabel();
    }

    private void clearForm() {
        tfDruh.clear();
        tfCena.clear();
        tfZvuk.clear();
        tfPocet.clear();
        tfDetail.clear();
        cbTyp.setValue("Strunovy");
        updateDetailLabel();
    }

    private void pridajNastroj() {
        try {
            Nastroj n = createFromForm();
            nastroje.add(n);
            clearForm();
        } catch (IllegalArgumentException ex) {
            showError(ex.getMessage());
        }
    }

    private void upravVybranyNastroj() {
        Nastroj selected = table.getSelectionModel().getSelectedItem();
        if (selected == null) {
            showError("Najprv vyber nástroj v tabuľke.");
            return;
        }

        try {
            Nastroj updated = createFromForm();
            int index = nastroje.indexOf(selected);
            nastroje.set(index, updated);
            table.getSelectionModel().select(index);
        } catch (IllegalArgumentException ex) {
            showError(ex.getMessage());
        }
    }

    private Nastroj createFromForm() {
        String druh = required(tfDruh.getText(), "Druh");
        String zvuk = required(tfZvuk.getText(), "Zvuk");
        double cena = parseDouble(tfCena.getText(), "Cena");
        int pocet = parseInt(tfPocet.getText(), "Počet");
        int detail = parseInt(tfDetail.getText(), lblDetail.getText());

        if (cena < 0 || pocet < 0 || detail < 1) {
            throw new IllegalArgumentException("Neplatné hodnoty: cena >= 0, počet >= 0 a detail >= 1.");
        }

        if ("Rytmicky".equals(cbTyp.getValue())) {
            return new RytmickyNastroj(druh, cena, zvuk, pocet, detail);
        }
        return new StrunovyNastroj(druh, cena, zvuk, pocet, detail);
    }

    private void nacitajZoSuboru(Stage stage) {
        FileChooser chooser = new FileChooser();
        chooser.setTitle("Načítať nástroje");
        File file = chooser.showOpenDialog(stage);
        if (file == null) {
            return;
        }

        ObservableList<Nastroj> loaded = FXCollections.observableArrayList();
        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = br.readLine()) != null) {
                String cleaned = line.trim();
                if (cleaned.isEmpty()) {
                    continue;
                }
                String[] p = cleaned.split(",");
                if (p.length < 6) {
                    continue;
                }
                String typ = p[0].trim();
                String druh = p[1].trim();
                double cena = Double.parseDouble(p[2].trim());
                String zvuk = p[3].trim();
                int pocet = Integer.parseInt(p[4].trim());
                int detail = Integer.parseInt(p[5].trim());

                if ("s".equals(typ)) {
                    loaded.add(new StrunovyNastroj(druh, cena, zvuk, pocet, detail));
                } else if ("r".equals(typ)) {
                    loaded.add(new RytmickyNastroj(druh, cena, zvuk, pocet, detail));
                }
            }
            nastroje.setAll(loaded);
            taVystup.setText("Načítaných nástrojov: " + loaded.size());
        } catch (IOException | NumberFormatException ex) {
            showError("Načítanie zlyhalo: " + ex.getMessage());
        }
    }

    private void ulozDoSuboru(Stage stage) {
        FileChooser chooser = new FileChooser();
        chooser.setTitle("Uložiť nástroje");
        File file = chooser.showSaveDialog(stage);
        if (file == null) {
            return;
        }

        try (BufferedWriter bw = new BufferedWriter(new FileWriter(file))) {
            for (Nastroj n : nastroje) {
                bw.write(n.toFileLine());
                bw.newLine();
            }
            taVystup.setText("Uložené do súboru: " + file.getAbsolutePath());
        } catch (IOException ex) {
            showError("Ukladanie zlyhalo: " + ex.getMessage());
        }
    }

    private void vypisSklad() {
        StringBuilder sb = new StringBuilder("=== Výpis skladu ===\n");
        for (Nastroj n : nastroje) {
            sb.append(n).append('\n');
        }
        taVystup.setText(sb.toString());
    }

    private void cenaSkladu() {
        double suma = 0;
        for (Nastroj n : nastroje) {
            suma += n.getCena() * n.getPocet();
        }
        taVystup.setText(String.format(Locale.US, "=== Cena skladu ===%n%.2f", suma));
    }

    private void skladHraj() {
        StringBuilder sb = new StringBuilder("=== Sklad hraj ===\n");
        for (Nastroj n : nastroje) {
            for (int i = 0; i < n.getPocet(); i++) {
                sb.append(n.hraj()).append('\n');
            }
        }
        taVystup.setText(sb.toString());
    }

    private void showError(String msg) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setHeaderText("Chyba");
        alert.setContentText(msg);
        alert.showAndWait();
    }

    private String required(String value, String fieldName) {
        String v = value == null ? "" : value.trim();
        if (v.isEmpty()) {
            throw new IllegalArgumentException("Pole '" + fieldName + "' je povinné.");
        }
        return v;
    }

    private double parseDouble(String value, String fieldName) {
        try {
            return Double.parseDouble(required(value, fieldName));
        } catch (NumberFormatException ex) {
            throw new IllegalArgumentException("Pole '" + fieldName + "' musí byť číslo.");
        }
    }

    private int parseInt(String value, String fieldName) {
        try {
            return Integer.parseInt(required(value, fieldName));
        } catch (NumberFormatException ex) {
            throw new IllegalArgumentException("Pole '" + fieldName + "' musí byť celé číslo.");
        }
    }

    public static void main(String[] args) {
        launch(args);
    }

    static abstract class Nastroj {
        private final String druh;
        private final double cena;
        private final String zvuk;
        private final int pocet;

        protected Nastroj(String druh, double cena, String zvuk, int pocet) {
            this.druh = druh;
            this.cena = cena;
            this.zvuk = zvuk;
            this.pocet = pocet;
        }

        public String getDruh() {
            return druh;
        }

        public double getCena() {
            return cena;
        }

        public String getZvuk() {
            return zvuk;
        }

        public int getPocet() {
            return pocet;
        }

        public String hraj() {
            return zvuk;
        }

        abstract String detailText();

        abstract String toFileLine();

        abstract String typ();
    }

    static final class StrunovyNastroj extends Nastroj {
        private final int pocetStrun;

        StrunovyNastroj(String druh, double cena, String zvuk, int pocet, int pocetStrun) {
            super(druh, cena, zvuk, pocet);
            this.pocetStrun = pocetStrun;
        }

        int getPocetStrun() {
            return pocetStrun;
        }

        @Override
        String detailText() {
            return "struny=" + pocetStrun;
        }

        @Override
        String toFileLine() {
            return String.format(Locale.US, "s,%s,%.2f,%s,%d,%d",
                    getDruh(), getCena(), getZvuk(), getPocet(), pocetStrun);
        }

        @Override
        String typ() {
            return "Strunovy";
        }

        @Override
        public String toString() {
            return String.format(Locale.US,
                    "StrunovyNastroj[druh=%s,cena=%.2f,zvuk=%s,pocet=%d,pocetStrun=%d]",
                    getDruh(), getCena(), getZvuk(), getPocet(), pocetStrun);
        }
    }

    static final class RytmickyNastroj extends Nastroj {
        private final int pocetZvukov;

        RytmickyNastroj(String druh, double cena, String zvuk, int pocet, int pocetZvukov) {
            super(druh, cena, zvuk, pocet);
            this.pocetZvukov = pocetZvukov;
        }

        int getPocetZvukov() {
            return pocetZvukov;
        }

        @Override
        String detailText() {
            return "zvuky=" + pocetZvukov;
        }

        @Override
        String toFileLine() {
            return String.format(Locale.US, "r,%s,%.2f,%s,%d,%d",
                    getDruh(), getCena(), getZvuk(), getPocet(), pocetZvukov);
        }

        @Override
        String typ() {
            return "Rytmicky";
        }

        @Override
        public String toString() {
            return String.format(Locale.US,
                    "RytmickyNastroj[druh=%s,cena=%.2f,zvuk=%s,pocet=%d,pocetZvukov=%d]",
                    getDruh(), getCena(), getZvuk(), getPocet(), pocetZvukov);
        }
    }
}
