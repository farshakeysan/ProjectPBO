package com.mycompany.jasarentalsepeda.view;

import com.mycompany.jasarentalsepeda.model.Rental;
import javafx.collections.FXCollections;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;
import java.text.NumberFormat;
import java.util.Locale;

public class RentalView {
    public final TextField idField = new TextField();
    public final TextField namaField = new TextField();
    public final TextField teleponField = new TextField();
    public final TextField sepedaField = new TextField();
    public final TextField remField = new TextField();
    public final TextField hargaField = new TextField();
    public final TextField lamaField = new TextField();
    public final ComboBox<String> satuanBox = new ComboBox<>(FXCollections.observableArrayList("Jam", "Hari"));
    public final Button tambahButton = new Button("Tambah Rental");
    public final Button hapusButton = new Button("Hapus Pilihan");
    public final Button exportButton = new Button("Export CSV");
    public final Button refreshButton = new Button("Tampilkan Semua");
    public final TextField searchField = new TextField();
    public final TableView<Rental> table = new TableView<>();
    public final Label statusLabel = new Label("Siap digunakan.");
    public final Label jumlahLabel = new Label("Total rental: 0");
    public final Label pendapatanLabel = new Label("Pendapatan: Rp0");

    public void show(Stage stage) {
        stage.setTitle("Jasa Rental Sepeda | JavaFX MVC");
        idField.setPromptText("Contoh: RNT001"); namaField.setPromptText("Nama pelanggan");
        teleponField.setPromptText("Nomor telepon"); sepedaField.setPromptText("Contoh: Road Bike");
        remField.setPromptText("Contoh: Hydraulic Disc Brake"); hargaField.setPromptText("Harga per satuan");
        lamaField.setPromptText("Lama sewa"); satuanBox.setPromptText("Satuan");
        searchField.setPromptText("Cari ID, nama, atau jenis sepeda...");

        TableColumn<Rental, String> idCol = new TableColumn<>("ID Rental");
        idCol.setCellValueFactory(c -> new javafx.beans.property.SimpleStringProperty(c.getValue().getIdRental()));
        TableColumn<Rental, String> namaCol = new TableColumn<>("Pelanggan");
        namaCol.setCellValueFactory(c -> new javafx.beans.property.SimpleStringProperty(c.getValue().getPelanggan().getNama()));
        TableColumn<Rental, String> telCol = new TableColumn<>("Telepon");
        telCol.setCellValueFactory(c -> new javafx.beans.property.SimpleStringProperty(c.getValue().getPelanggan().getNomorTelepon()));
        TableColumn<Rental, String> sepedaCol = new TableColumn<>("Sepeda");
        sepedaCol.setCellValueFactory(c -> new javafx.beans.property.SimpleStringProperty(c.getValue().getJenisSepeda()));
        TableColumn<Rental, String> remCol = new TableColumn<>("Jenis Rem");
        remCol.setCellValueFactory(c -> new javafx.beans.property.SimpleStringProperty(c.getValue().getJenisRem()));
        TableColumn<Rental, String> durasiCol = new TableColumn<>("Durasi");
        durasiCol.setCellValueFactory(c -> new javafx.beans.property.SimpleStringProperty(c.getValue().getLamaSewa() + " " + c.getValue().getSatuanSewa()));
        TableColumn<Rental, String> totalCol = new TableColumn<>("Total Biaya");
        totalCol.setCellValueFactory(c -> new javafx.beans.property.SimpleStringProperty(rupiah(c.getValue().hitungTotal())));
        table.getColumns().addAll(idCol, namaCol, telCol, sepedaCol, remCol, durasiCol, totalCol);
        table.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);
        table.setPlaceholder(new Label("Belum ada data rental."));

        GridPane form = new GridPane();
        form.setHgap(10); form.setVgap(9);
        addField(form, 0, 0, "ID Rental", idField); addField(form, 1, 0, "Nama Pelanggan", namaField);
        addField(form, 0, 1, "Nomor Telepon", teleponField); addField(form, 1, 1, "Jenis Sepeda", sepedaField);
        addField(form, 0, 2, "Jenis Rem", remField); addField(form, 1, 2, "Harga Sewa (Rp)", hargaField);
        addField(form, 0, 3, "Lama Sewa", lamaField); addField(form, 1, 3, "Satuan Sewa", satuanBox);
        ColumnConstraints c1 = new ColumnConstraints(); c1.setPercentWidth(50);
        ColumnConstraints c2 = new ColumnConstraints(); c2.setPercentWidth(50);
        form.getColumnConstraints().addAll(c1, c2);

        HBox actions = new HBox(10, tambahButton, hapusButton, exportButton);
        HBox search = new HBox(10, searchField, refreshButton); HBox.setHgrow(searchField, Priority.ALWAYS);
        HBox summary = new HBox(24, jumlahLabel, pendapatanLabel);
        VBox root = new VBox(14, heading(), form, actions, new Separator(), search, table, summary, statusLabel);
        root.setPadding(new Insets(22)); VBox.setVgrow(table, Priority.ALWAYS);
        root.setStyle("-fx-background-color: #f4f7fb; -fx-font-family: 'Arial';");
        form.setStyle("-fx-background-color: white; -fx-padding: 16; -fx-background-radius: 10;");
        tambahButton.setStyle("-fx-background-color: #1769aa; -fx-text-fill: white; -fx-font-weight: bold;");
        stage.setScene(new Scene(root, 1100, 720)); stage.setMinWidth(900); stage.setMinHeight(650); stage.show();
    }

    private VBox heading() {
        Label title = new Label("JASA RENTAL SEPEDA"); title.setStyle("-fx-font-size: 23px; -fx-font-weight: bold; -fx-text-fill: #17324d;");
        Label subtitle = new Label("Manajemen data rental sepeda | JavaFX • MVC • File I/O");
        subtitle.setStyle("-fx-text-fill: #64748b;"); return new VBox(4, title, subtitle);
    }
    private void addField(GridPane grid, int col, int row, String label, Control control) {
        VBox box = new VBox(5, new Label(label), control); GridPane.setHgrow(box, Priority.ALWAYS);
        control.setMaxWidth(Double.MAX_VALUE); grid.add(box, col, row);
    }
    public void setStatus(String text) { statusLabel.setText(text); }
    public void updateSummary(int count, long income) { jumlahLabel.setText("Total rental: " + count); pendapatanLabel.setText("Pendapatan: " + rupiah(income)); }
    public void clearForm() { idField.clear(); namaField.clear(); teleponField.clear(); sepedaField.clear(); remField.clear(); hargaField.clear(); lamaField.clear(); satuanBox.getSelectionModel().clearSelection(); }
    public void showError(String message) { new Alert(Alert.AlertType.ERROR, message, ButtonType.OK).showAndWait(); }
    public void showInfo(String message) { new Alert(Alert.AlertType.INFORMATION, message, ButtonType.OK).showAndWait(); }
    private String rupiah(long value) { return NumberFormat.getCurrencyInstance(new Locale("id", "ID")).format(value); }
}
