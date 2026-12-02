package com.example.praktikum6;

import javafx.application.Application;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.scene.Scene;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;

public class HelloApplication extends Application {

    @Override
    public void start(Stage stage) {
        TableView<Mahasiswa> table = new TableView<>();

        TableColumn<Mahasiswa, String> colNim = new TableColumn<>("NIM");
        colNim.setCellValueFactory(new PropertyValueFactory<>("nim"));

        TableColumn<Mahasiswa, String> colNama = new TableColumn<>("Nama");
        colNama.setCellValueFactory(new PropertyValueFactory<>("nama"));

        table.getColumns().add(colNim);
        table.getColumns().add(colNama);

        // 10 data hardcode
        ObservableList<Mahasiswa> data = FXCollections.observableArrayList(
                new Mahasiswa(1, "John",   "123"),
                new Mahasiswa(2, "Jane",   "124"),
                new Mahasiswa(3, "Jono",   "124123"),
                new Mahasiswa(4, "Agus",   "1241234"),
                new Mahasiswa(5, "Budi",   "1241235"),
                new Mahasiswa(6, "Citra",  "1241236"),
                new Mahasiswa(7, "Dewi",   "1241237"),
                new Mahasiswa(8, "Eko",    "1241238"),
                new Mahasiswa(9, "Fajar",  "1241239"),
                new Mahasiswa(10, "Gita",  "1241240")
        );
        table.setItems(data);

        Scene scene = new Scene(table, 300, 400);
        stage.setTitle("Data Mahasiswa");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }
}