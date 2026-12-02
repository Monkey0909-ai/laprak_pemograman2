module com.example.praktikum6 {
    requires javafx.controls;
    requires javafx.fxml;

    opens com.example.praktikum6 to javafx.fxml, javafx.base;
    exports com.example.praktikum6;
}