package com.example.praktikum7.dao;

import com.example.praktikum7.Koneksi;
import com.example.praktikum7.model.*;
import java.sql.*;
import java.sql.Date;
import java.util.*;

public class PenjualanDAO {
    public List<Penjualan> getAll() throws SQLException {
        String sql = "SELECT * FROM penjualan "
                + "JOIN pelanggan USING (pelanggan_id) "
                + "JOIN buku USING (buku_id) ORDER BY penjualan_id";
        List<Penjualan> list = new ArrayList<>();
        try (Connection c = Koneksi.get();
             Statement s = c.createStatement();
             ResultSet r = s.executeQuery(sql)) {
            while (r.next()) {
                Pelanggan p = new Pelanggan(r.getInt("pelanggan_id"), r.getString("nama"),
                        r.getString("email"), r.getString("telepon"));
                Buku b = new Buku(r.getInt("buku_id"), r.getString("judul"),
                        r.getString("penulis"), r.getDouble("harga"), r.getInt("stok"));
                list.add(new Penjualan(r.getInt("penjualan_id"), r.getInt("jumlah"),
                        r.getDouble("total_harga"), r.getDate("tanggal").toLocalDate(), p, b));
            }
        }
        return list;
    }

    // Jika ada error sebelum commit(), semua perubahan otomatis dibatalkan
    public void tambah(Penjualan p) throws SQLException {
        try (Connection c = Koneksi.get()) {
            c.setAutoCommit(false);
            double total = ambilStok(c, p);
            jalankan(c, "INSERT INTO penjualan(jumlah,total_harga,tanggal,pelanggan_id,buku_id) "
                            + "VALUES(?,?,?,?,?)",
                    p.getJumlah(), total, Date.valueOf(p.getTanggal()),
                    p.getPelangganId(), p.getBukuId());
            c.commit();
        }
    }

    public void ubah(Penjualan p) throws SQLException {
        try (Connection c = Koneksi.get()) {
            c.setAutoCommit(false);
            kembalikanStok(c, p.getPenjualanId());
            double total = ambilStok(c, p);
            jalankan(c, "UPDATE penjualan SET jumlah=?, total_harga=?, tanggal=?, "
                            + "pelanggan_id=?, buku_id=? WHERE penjualan_id=?",
                    p.getJumlah(), total, Date.valueOf(p.getTanggal()),
                    p.getPelangganId(), p.getBukuId(), p.getPenjualanId());
            c.commit();
        }
    }

    public void hapus(int id) throws SQLException {
        try (Connection c = Koneksi.get()) {
            c.setAutoCommit(false);
            kembalikanStok(c, id);
            jalankan(c, "DELETE FROM penjualan WHERE penjualan_id=?", id);
            c.commit();
        }
    }

    // Cek dan kurangi stok, lalu kembalikan total harga
    private double ambilStok(Connection c, Penjualan p) throws SQLException {
        double harga;
        try (PreparedStatement ps = c.prepareStatement(
                "SELECT harga, stok FROM buku WHERE buku_id=? FOR UPDATE")) {
            ps.setInt(1, p.getBukuId());
            ResultSet r = ps.executeQuery();
            if (!r.next() || r.getInt("stok") < p.getJumlah()) {
                throw new SQLException("Stok buku tidak cukup.");
            }
            harga = r.getDouble("harga");
        }
        jalankan(c, "UPDATE buku SET stok = stok - ? WHERE buku_id=?",
                p.getJumlah(), p.getBukuId());
        return harga * p.getJumlah();
    }

    private void kembalikanStok(Connection c, int penjualanId) throws SQLException {
        jalankan(c, "UPDATE buku JOIN penjualan USING (buku_id) "
                + "SET buku.stok = buku.stok + penjualan.jumlah "
                + "WHERE penjualan.penjualan_id=?", penjualanId);
    }

    private void jalankan(Connection c, String sql, Object... nilai) throws SQLException {
        try (PreparedStatement ps = c.prepareStatement(sql)) {
            for (int i = 0; i < nilai.length; i++) {
                ps.setObject(i + 1, nilai[i]);
            }
            ps.executeUpdate();
        }
    }
}