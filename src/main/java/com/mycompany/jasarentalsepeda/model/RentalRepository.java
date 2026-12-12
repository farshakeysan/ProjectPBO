package com.mycompany.jasarentalsepeda.model;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class RentalRepository {
    private final ArrayList<Rental> daftarRental = new ArrayList<>();
    private final HashMap<String, Rental> rentalById = new HashMap<>();

    public void tambah(Rental rental) {
        if (rentalById.containsKey(rental.getIdRental())) throw new IllegalArgumentException("ID rental sudah digunakan.");
        daftarRental.add(rental);
        rentalById.put(rental.getIdRental(), rental);
    }

    public boolean hapus(String id) {
        Rental rental = rentalById.remove(id);
        return rental != null && daftarRental.remove(rental);
    }

    public List<Rental> semua() { return new ArrayList<>(daftarRental); }
    public Rental cari(String id) { return rentalById.get(id); }
    public List<Rental> cariNama(String kataKunci) {
        String key = kataKunci.toLowerCase();
        return daftarRental.stream()
                .filter(r -> r.getPelanggan().getNama().toLowerCase().contains(key)
                        || r.getIdRental().toLowerCase().contains(key)
                        || r.getJenisSepeda().toLowerCase().contains(key))
                .collect(Collectors.toList());
    }
    public long totalPendapatan() { return daftarRental.stream().mapToLong(Rental::hitungTotal).sum(); }
    public int jumlah() { return daftarRental.size(); }
    public void gantiSemua(List<Rental> data) {
        daftarRental.clear(); rentalById.clear();
        for (Rental rental : data) tambah(rental);
    }
    public Map<String, Rental> getRentalById() { return Map.copyOf(rentalById); }
}
