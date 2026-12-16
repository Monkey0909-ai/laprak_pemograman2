package com.example.praktikum7.view;

import com.example.praktikum7.dao.BukuDAO;
import com.example.praktikum7.model.Buku;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.geometry.Insets;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import java.util.function.Function;

public class BukuTab extends Tab {
    private final BukuDAO dao = new BukuDAO();
    private final TableView<Buku> tabel = new TableView<>();
    private final TextField judul = new TextField();
    private final TextField penulis = new TextField();
    private final TextField harga = new TextField();
    private final TextField stok = new TextField();

    public BukuTab() {
        super("Data Buku");

        GridPane form = new GridPane();
        form.setHgap(10);
        form.setVgap(10);
        form.addRow(0, new Label("Judul"), judul);
        form.addRow(1, new Label("Penulis"), penulis);
        form.addRow(2, new Label("Harga"), harga);
        form.addRow(3, new Label("Stok"), stok);

        Button add = new Button("Add");
        Button edit = new Button("Edit");
        Button delete = new Button("Delete");
        add.setOnAction(e -> proses("add"));
        edit.setOnAction(e -> proses("edit"));
        delete.setOnAction(e -> proses("delete"));

        kolom("Judul", b -> b.getJudul());
        kolom("Penulis", b -> b.getPenulis());
        kolom("Harga", b -> String.format("%.0f", b.getHarga()));
        kolom("Stok", b -> String.valueOf(b.getStok()));

        tabel.getSelectionModel().selectedItemProperty().addListener((o, lama, b) -> {
            if (b != null) {
                judul.setText(b.getJudul());
                penulis.setText(b.getPenulis());
                harga.setText(String.format("%.0f", b.getHarga()));
                stok.setText(String.valueOf(b.getStok()));
            }
        });

        VBox root = new VBox(10, form, new HBox(10, add, edit, delete), tabel);
        root.setPadding(new Insets(15));
        setContent(root);
        setOnSelectionChanged(e -> { if (isSelected()) muat(); });
        muat();
    }

    private void kolom(String nama, Function<Buku, String> ambil) {
        TableColumn<Buku, String> k = new TableColumn<>(nama);
        k.setCellValueFactory(d -> new SimpleStringProperty(ambil.apply(d.getValue())));
        k.setPrefWidth(160);
        tabel.getColumns().add(k);
    }

    private void proses(String aksi) {
        Buku pilih = tabel.getSelectionModel().getSelectedItem();
        if (!aksi.equals("add") && pilih == null) {
            pesan("Pilih data di tabel dulu.");
            return;
        }
        try {
            if (aksi.equals("delete")) {
                dao.hapus(pilih.getBukuId());
            } else {
                if (judul.getText().isBlank()) {
                    pesan("Judul wajib diisi.");
                    return;
                }
                int id = pilih == null ? 0 : pilih.getBukuId();
                Buku b = new Buku(id, judul.getText(), penulis.getText(),
                        Double.parseDouble(harga.getText()), Integer.parseInt(stok.getText()));
                if (aksi.equals("add")) dao.tambah(b);
                else dao.ubah(b);
            }
            judul.clear();
            penulis.clear();
            harga.clear();
            stok.clear();
            muat();
        } catch (NumberFormatException ex) {
            pesan("Harga dan Stok harus angka, tanpa titik atau Rp.");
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