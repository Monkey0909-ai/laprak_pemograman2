package com.example.praktikum7.model;

import java.time.LocalDate;

public class Penjualan {
    private int penjualanId;
    private int jumlah;
    private double totalHarga;
    private LocalDate tanggal;
    private Pelanggan pelanggan; // relasi ke Pelanggan (pelanggan_id)
    private Buku buku;           // relasi ke Buku (buku_id)

    public Penjualan(int penjualanId, int jumlah, double totalHarga, LocalDate tanggal,
                     Pelanggan pelanggan, Buku buku) {
        this.penjualanId = penjualanId;
        this.jumlah = jumlah;
        this.totalHarga = totalHarga;
        this.tanggal = tanggal;
        this.pelanggan = pelanggan;
        this.buku = buku;
    }

    public int getPenjualanId() { return penjualanId; }
    public void setPenjualanId(int penjualanId) { this.penjualanId = penjualanId; }

    public int getJumlah() { return jumlah; }
    public void setJumlah(int jumlah) { this.jumlah = jumlah; }

    public double getTotalHarga() { return totalHarga; }
    public void setTotalHarga(double totalHarga) { this.totalHarga = totalHarga; }

    public LocalDate getTanggal() { return tanggal; }
    public void setTanggal(LocalDate tanggal) { this.tanggal = tanggal; }

    public Pelanggan getPelanggan() { return pelanggan; }
    public void setPelanggan(Pelanggan pelanggan) { this.pelanggan = pelanggan; }

    public Buku getBuku() { return buku; }
    public void setBuku(Buku buku) { this.buku = buku; }

    public int getPelangganId() { return pelanggan.getPelangganId(); }
    public void setPelangganId(int id) { pelanggan.setPelangganId(id); }

    public int getBukuId() { return buku.getBukuId(); }
    public void setBukuId(int id) { buku.setBukuId(id); }
}