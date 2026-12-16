package com.example.praktikum7.dao;

import com.example.praktikum7.Koneksi;
import com.example.praktikum7.model.Buku;
import java.sql.*;
import java.util.*;

public class BukuDAO {
    public List<Buku> getAll() throws SQLException {
        List<Buku> list = new ArrayList<>();
        try (Connection c = Koneksi.get();
             Statement s = c.createStatement();
             ResultSet r = s.executeQuery("SELECT * FROM buku")) {
            while (r.next()) {
                list.add(new Buku(r.getInt("buku_id"), r.getString("judul"),
                        r.getString("penulis"), r.getDouble("harga"), r.getInt("stok")));
            }
        }
        return list;
    }

    public void tambah(Buku b) throws SQLException {
        jalankan("INSERT INTO buku(judul,penulis,harga,stok) VALUES(?,?,?,?)",
                b.getJudul(), b.getPenulis(), b.getHarga(), b.getStok());
    }

    public void ubah(Buku b) throws SQLException {
        jalankan("UPDATE buku SET judul=?, penulis=?, harga=?, stok=? WHERE buku_id=?",
                b.getJudul(), b.getPenulis(), b.getHarga(), b.getStok(), b.getBukuId());
    }

    public void hapus(int id) throws SQLException {
        jalankan("DELETE FROM buku WHERE buku_id=?", id);
    }

    private void jalankan(String sql, Object... nilai) throws SQLException {
        try (Connection c = Koneksi.get();
             PreparedStatement ps = c.prepareStatement(sql)) {
            for (int i = 0; i < nilai.length; i++) {
                ps.setObject(i + 1, nilai[i]);
            }
            ps.executeUpdate();
        }
    }
}