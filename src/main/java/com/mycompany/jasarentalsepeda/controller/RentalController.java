package com.mycompany.jasarentalsepeda.controller;

import com.mycompany.jasarentalsepeda.model.*;
import com.mycompany.jasarentalsepeda.view.RentalView;
import javafx.collections.FXCollections;
import javafx.stage.Stage;
import java.io.IOException;

public class RentalController {
    private final RentalRepository repository = new RentalRepository();
    private final FileService fileService = new FileService();
    private final RentalView view;

    public RentalController(RentalView view) { this.view = view; }

    public void start(Stage stage) {
        view.show(stage);
        view.tambahButton.setOnAction(event -> tambahRental());
        view.hapusButton.setOnAction(event -> hapusRental());
        view.exportButton.setOnAction(event -> exportCsv());
        view.refreshButton.setOnAction(event -> tampilkanSemua());
        view.searchField.textProperty().addListener((obs, oldValue, newValue) ->
                view.table.setItems(FXCollections.observableArrayList(repository.cariNama(newValue == null ? "" : newValue.trim()))));
        loadData();
    }

    private void tambahRental() {
        try {
            String id = required(view.idField.getText(), "ID rental");
            String nama = required(view.namaField.getText(), "Nama pelanggan");
            String telepon = required(view.teleponField.getText(), "Nomor telepon");
            String sepeda = required(view.sepedaField.getText(), "Jenis sepeda");
            String rem = required(view.remField.getText(), "Jenis rem");
            int harga = Integer.parseInt(required(view.hargaField.getText(), "Harga sewa"));
            int lama = Integer.parseInt(required(view.lamaField.getText(), "Lama sewa"));
            String satuan = view.satuanBox.getValue();
            if (satuan == null) throw new IllegalArgumentException("Pilih satuan sewa.");
            Rental rental = new JasaRentalSepeda(id, new Pelanggan(nama, telepon), sepeda, harga, lama, satuan, rem);
            repository.tambah(rental);
            simpanData(); tampilkanSemua(); view.clearForm();
            view.setStatus("Data rental " + id + " berhasil ditambahkan.");
        } catch (NumberFormatException e) {
            view.showError("Harga dan lama sewa harus berupa angka bulat.");
        } catch (IllegalArgumentException e) {
            view.showError(e.getMessage());
        } catch (IOException e) {
            view.showError("Data masuk, tetapi gagal disimpan: " + e.getMessage());
        } finally {
            view.idField.requestFocus();
        }
    }

    private void hapusRental() {
        Rental selected = view.table.getSelectionModel().getSelectedItem();
        if (selected == null) { view.showError("Pilih data rental pada tabel terlebih dahulu."); return; }
        try {
            repository.hapus(selected.getIdRental()); simpanData(); tampilkanSemua();
            view.setStatus("Data " + selected.getIdRental() + " berhasil dihapus.");
        } catch (IOException e) { view.showError("Gagal menyimpan perubahan: " + e.getMessage()); }
    }

    private void exportCsv() {
        try {
            fileService.exportCsv(repository.semua());
            view.showInfo("Data berhasil diekspor ke: " + fileService.getCsvFile().toAbsolutePath());
            view.setStatus("Export CSV berhasil.");
        } catch (IOException e) { view.showError("Export gagal: " + e.getMessage()); }
    }

    private void loadData() {
        try {
            repository.gantiSemua(fileService.loadSerialized());
            tampilkanSemua(); view.setStatus("Data tersimpan berhasil dimuat.");
        } catch (IOException | ClassNotFoundException | RuntimeException e) {
            view.showError("Gagal membaca data tersimpan: " + e.getMessage());
            view.setStatus("Aplikasi berjalan dengan data kosong.");
        } finally {
            view.table.refresh();
        }
    }

    private void simpanData() throws IOException { fileService.saveSerialized(repository.semua()); }
    private void tampilkanSemua() {
        view.table.setItems(FXCollections.observableArrayList(repository.semua()));
        view.updateSummary(repository.jumlah(), repository.totalPendapatan());
    }
    private String required(String value, String field) {
        if (value == null || value.isBlank()) throw new IllegalArgumentException(field + " wajib diisi.");
        return value.trim();
    }
}
