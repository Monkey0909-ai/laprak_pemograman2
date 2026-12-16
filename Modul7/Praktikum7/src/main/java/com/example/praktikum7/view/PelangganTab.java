package com.example.praktikum7.view;

import com.example.praktikum7.dao.PelangganDAO;
import com.example.praktikum7.model.Pelanggan;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.geometry.Insets;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import java.util.function.Function;

public class PelangganTab extends Tab {
    private final PelangganDAO dao = new PelangganDAO();
    private final TableView<Pelanggan> tabel = new TableView<>();
    private final TextField nama = new TextField();
    private final TextField email = new TextField();
    private final TextField telepon = new TextField();

    public PelangganTab() {
        super("Data Pelanggan");

        GridPane form = new GridPane();
        form.setHgap(10);
        form.setVgap(10);
        form.addRow(0, new Label("Nama"), nama);
        form.addRow(1, new Label("Email"), email);
        form.addRow(2, new Label("Telepon"), telepon);

        Button add = new Button("Add");
        Button edit = new Button("Edit");
        Button delete = new Button("Delete");
        add.setOnAction(e -> proses("add"));
        edit.setOnAction(e -> proses("edit"));
        delete.setOnAction(e -> proses("delete"));

        kolom("Nama", Pelanggan::getNama);
        kolom("Email", Pelanggan::getEmail);
        kolom("Telepon", Pelanggan::getTelepon);

        tabel.getSelectionModel().selectedItemProperty().addListener((o, lama, p) -> {
            if (p != null) {
                nama.setText(p.getNama());
                email.setText(p.getEmail());
                telepon.setText(p.getTelepon());
            }
        });

        VBox root = new VBox(10, form, new HBox(10, add, edit, delete), tabel);
        root.setPadding(new Insets(15));
        setContent(root);
        muat();
    }

    private void kolom(String judul, Function<Pelanggan, String> ambil) {
        TableColumn<Pelanggan, String> k = new TableColumn<>(judul);
        k.setCellValueFactory(d -> new SimpleStringProperty(ambil.apply(d.getValue())));
        k.setPrefWidth(180);
        tabel.getColumns().add(k);
    }

    private void proses(String aksi) {
        Pelanggan pilih = tabel.getSelectionModel().getSelectedItem();
        if (!aksi.equals("add") && pilih == null) {
            pesan("Pilih data di tabel dulu.");
            return;
        }
        if (!aksi.equals("delete") && nama.getText().isBlank()) {
            pesan("Nama wajib diisi.");
            return;
        }
        try {
            int id = pilih == null ? 0 : pilih.getPelangganId();
            Pelanggan p = new Pelanggan(id, nama.getText(), email.getText(), telepon.getText());
            if (aksi.equals("add")) dao.tambah(p);
            else if (aksi.equals("edit")) dao.ubah(p);
            else dao.hapus(id);
            nama.clear();
            email.clear();
            telepon.clear();
            muat();
        } catch (Exception ex) {
            pesan(ex.getMessage());
        }
    }

    private void muat() {
        try {
            tabel.setItems(FXCollections.observableArrayList(dao.getAll()));
        } catch (Exception ex) {
            pesan(ex.getMessage());
        }
    }

    private void pesan(String teks) {
        new Alert(Alert.AlertType.WARNING, teks).showAndWait();
    }
}