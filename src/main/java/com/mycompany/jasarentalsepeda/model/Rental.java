package com.mycompany.jasarentalsepeda.model;

import java.io.Serializable;

public abstract class Rental implements Serializable {
    private static final long serialVersionUID = 1L;
    private final String idRental;
    private final Pelanggan pelanggan;
    private final String jenisSepeda;
    private final int hargaSewa;
    private final int lamaSewa;
    private final String satuanSewa;

    protected Rental(String idRental, Pelanggan pelanggan, String jenisSepeda,
                     int hargaSewa, int lamaSewa, String satuanSewa) {
        if (idRental == null || idRental.isBlank()) throw new IllegalArgumentException("ID rental wajib diisi.");
        if (pelanggan == null) throw new IllegalArgumentException("Data pelanggan tidak valid.");
        if (jenisSepeda == null || jenisSepeda.isBlank()) throw new IllegalArgumentException("Jenis sepeda wajib diisi.");
        if (hargaSewa <= 0) throw new IllegalArgumentException("Harga sewa harus lebih dari 0.");
        if (lamaSewa <= 0) throw new IllegalArgumentException("Lama sewa harus lebih dari 0.");
        if (!"Jam".equals(satuanSewa) && !"Hari".equals(satuanSewa)) throw new IllegalArgumentException("Satuan sewa tidak valid.");
        this.idRental = idRental.trim();
        this.pelanggan = pelanggan;
        this.jenisSepeda = jenisSepeda.trim();
        this.hargaSewa = hargaSewa;
        this.lamaSewa = lamaSewa;
        this.satuanSewa = satuanSewa;
    }

    public String getIdRental() { return idRental; }
    public Pelanggan getPelanggan() { return pelanggan; }
    public String getJenisSepeda() { return jenisSepeda; }
    public int getHargaSewa() { return hargaSewa; }
    public int getLamaSewa() { return lamaSewa; }
    public String getSatuanSewa() { return satuanSewa; }
    public long hitungTotal() { return (long) hargaSewa * lamaSewa; }
    public abstract String getJenisRem();
}
