module com.example.demo {
    requires javafx.controls;
    requires javafx.fxml;

    exports com.example.demo;
    exports com.example.demo.ulohy;
    exports nastroje;
    exports uloha1;
    exports uloha2;
    exports uloha3;

    opens com.example.demo to javafx.fxml;
}
