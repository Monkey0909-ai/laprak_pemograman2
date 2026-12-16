package com.example.praktikum7.view;

import com.example.praktikum7.dao.*;
import com.example.praktikum7.model.*;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.geometry.Insets;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import java.time.LocalDate;
import java.util.function.Function;

public class PenjualanTab extends Tab {
    private final PenjualanDAO dao = new PenjualanDAO();
    private final TableView<Penjualan> tabel = new TableView<>();
    private final ComboBox<Pelanggan> pelanggan = new ComboBox<>();
    private final ComboBox<Buku> buku = new ComboBox<>();
    private final TextField jumlah = new TextField();
    private final DatePicker tanggal = new DatePicker(LocalDate.now());

    public PenjualanTab() {
        super("Data Penjualan");

        GridPane form = new GridPane();
        form.setHgap(10);
        form.setVgap(10);
        form.addRow(0, new Label("Pelanggan"), pelanggan);
        form.addRow(1, new Label("Buku"), buku);
        form.addRow(2, new Label("Jumlah"), jumlah);
        form.addRow(3, new Label("Tanggal"), tanggal);

        Button add = new Button("Add");
        Button edit = new Button("Edit");
        Button delete = new Button("Delete");
        add.setOnAction(e -> proses("add"));
        edit.setOnAction(e -> proses("edit"));
        delete.setOnAction(e -> proses("delete"));

        kolom("Pelanggan", p -> p.getPelanggan().getNama());
        kolom("Buku", p -> p.getBuku().getJudul());
        kolom("Jumlah", p -> String.valueOf(p.getJumlah()));
        kolom("Total Harga", p -> String.format("%.0f", p.getTotalHarga()));
        kolom("Tanggal", p -> p.getTanggal().toString());

        tabel.getSelectionModel().selectedItemProperty().addListener((o, lama, p) -> {
            if (p != null) {
                pilihData(p);
            }
        });

        VBox root = new VBox(10, form, new HBox(10, add, edit, delete), tabel);
        root.setPadding(new Insets(15));
        setContent(root);
        // muat ulang agar pelanggan dan buku baru ikut muncul
        setOnSelectionChanged(e -> { if (isSelected()) muat(); });
        muat();
    }

    private void pilihData(Penjualan p) {
        for (Pelanggan x : pelanggan.getItems()) {
            if (x.getPelangganId() == p.getPelangganId()) pelanggan.setValue(x);
        }
        for (Buku x : buku.getItems()) {
            if (x.getBukuId() == p.getBukuId()) buku.setValue(x);
        }
        jumlah.setText(String.valueOf(p.getJumlah()));
        tanggal.setValue(p.getTanggal());
    }

    private void kolom(String nama, Function<Penjualan, String> ambil) {
        TableColumn<Penjualan, String> k = new TableColumn<>(nama);
        k.setCellValueFactory(d -> new SimpleStringProperty(ambil.apply(d.getValue())));
        k.setPrefWidth(140);
        tabel.getColumns().add(k);
    }

    private void proses(String aksi) {
        Penjualan pilih = tabel.getSelectionModel().getSelectedItem();
        if (!aksi.equals("add") && pilih == null) {
            pesan("Pilih data di tabel dulu.");
            return;
        }
        try {
            if (aksi.equals("delete")) {
                dao.hapus(pilih.getPenjualanId());
            } else {
                if (pelanggan.getValue() == null || buku.getValue() == null
                        || tanggal.getValue() == null) {
                    pesan("Pelanggan, Buku, dan Tanggal wajib diisi.");
                    return;
                }
                int n = Integer.parseInt(jumlah.getText().trim());
                if (n <= 0) {
                    pesan("Jumlah harus lebih dari 0.");
                    return;
                }
                int id = pilih == null ? 0 : pilih.getPenjualanId();
                // total harga dihitung di DAO
                Penjualan p = new Penjualan(id, n, 0, tanggal.getValue(),
                        pelanggan.getValue(), buku.getValue());
                if (aksi.equals("add")) dao.tambah(p);
                else dao.ubah(p);
            }
            pelanggan.setValue(null);
            buku.setValue(null);
            jumlah.clear();
            tanggal.setValue(LocalDate.now());
            muat();
        } catch (NumberFormatException ex) {
            pesan("Jumlah harus angka.");
        } catch (Exception ex) {
            pesan(ex.getMessage());
        }
    }

    private void muat() {
        try {
            pelanggan.setItems(FXCollections.observableArrayList(new PelangganDAO().getAll()));
            buku.setItems(FXCollections.observableArrayList(new BukuDAO().getAll()));
            tabel.setItems(FXCollections.observableArrayList(dao.getAll()));
        } catch (Exception ex) {
            pesan(ex.getMessage());
        }
    }

    private void pesan(String teks) {
        new Alert(Alert.AlertType.WARNING, teks).showAndWait();
    }
}