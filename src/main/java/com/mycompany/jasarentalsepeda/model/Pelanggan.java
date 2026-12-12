package com.mycompany.jasarentalsepeda.model;

import java.io.Serializable;

public class Pelanggan implements Serializable {
    private static final long serialVersionUID = 1L;
    private final String nama;
    private final String nomorTelepon;

    public Pelanggan(String nama, String nomorTelepon) {
        if (nama == null || nama.isBlank()) throw new IllegalArgumentException("Nama pelanggan wajib diisi.");
        if (nomorTelepon == null || nomorTelepon.isBlank()) throw new IllegalArgumentException("Nomor telepon wajib diisi.");
        this.nama = nama.trim();
        this.nomorTelepon = nomorTelepon.trim();
    }

    public String getNama() { return nama; }
    public String getNomorTelepon() { return nomorTelepon; }
}
