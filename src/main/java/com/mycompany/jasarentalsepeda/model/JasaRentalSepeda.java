package com.mycompany.jasarentalsepeda.model;

public class JasaRentalSepeda extends Rental {
    private static final long serialVersionUID = 1L;
    private final String jenisRem;

    public JasaRentalSepeda(String idRental, Pelanggan pelanggan, String jenisSepeda,
                            int hargaSewa, int lamaSewa, String satuanSewa, String jenisRem) {
        super(idRental, pelanggan, jenisSepeda, hargaSewa, lamaSewa, satuanSewa);
        if (jenisRem == null || jenisRem.isBlank()) throw new IllegalArgumentException("Jenis rem wajib diisi.");
        this.jenisRem = jenisRem.trim();
    }

    @Override public String getJenisRem() { return jenisRem; }
}
