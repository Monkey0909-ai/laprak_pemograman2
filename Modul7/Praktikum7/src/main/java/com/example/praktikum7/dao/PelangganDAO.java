package com.example.praktikum7.dao;

import com.example.praktikum7.Koneksi;
import com.example.praktikum7.model.Pelanggan;
import java.sql.*;
import java.util.*;

public class PelangganDAO {
    public List<Pelanggan> getAll() throws SQLException {
        List<Pelanggan> list = new ArrayList<>();
        try (Connection c = Koneksi.get();
             Statement s = c.createStatement();
             ResultSet r = s.executeQuery("SELECT * FROM pelanggan")) {
            while (r.next()) {
                list.add(new Pelanggan(r.getInt("pelanggan_id"), r.getString("nama"),
                        r.getString("email"), r.getString("telepon")));
            }
        }
        return list;
    }

    public void tambah(Pelanggan p) throws SQLException {
        jalankan("INSERT INTO pelanggan(nama,email,telepon) VALUES(?,?,?)",
                p.getNama(), p.getEmail(), p.getTelepon());
    }

    public void ubah(Pelanggan p) throws SQLException {
        jalankan("UPDATE pelanggan SET nama=?, email=?, telepon=? WHERE pelanggan_id=?",
                p.getNama(), p.getEmail(), p.getTelepon(), p.getPelangganId());
    }

    public void hapus(int id) throws SQLException {
        jalankan("DELETE FROM pelanggan WHERE pelanggan_id=?", id);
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