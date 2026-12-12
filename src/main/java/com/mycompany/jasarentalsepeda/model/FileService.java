package com.mycompany.jasarentalsepeda.model;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class FileService {
    private final Path dataDirectory = Path.of("data");
    private final Path objectFile = dataDirectory.resolve("rental.ser");
    private final Path csvFile = dataDirectory.resolve("rental.csv");

    public List<Rental> loadSerialized() throws IOException, ClassNotFoundException {
        if (!Files.exists(objectFile)) return new ArrayList<>();
        ObjectInputStream input = null;
        try {
            input = new ObjectInputStream(new FileInputStream(objectFile.toFile()));
            Object object = input.readObject();
            if (!(object instanceof List<?> list)) throw new IOException("Format file data tidak sesuai.");
            List<Rental> result = new ArrayList<>();
            for (Object item : list) {
                if (!(item instanceof Rental rental)) throw new IOException("Isi file rental tidak valid.");
                result.add(rental);
            }
            return result;
        } finally {
            if (input != null) input.close();
        }
    }

    public void saveSerialized(List<Rental> rentals) throws IOException {
        Files.createDirectories(dataDirectory);
        ObjectOutputStream output = null;
        try {
            output = new ObjectOutputStream(new FileOutputStream(objectFile.toFile()));
            output.writeObject(new ArrayList<>(rentals));
            output.flush();
        } finally {
            if (output != null) output.close();
        }
    }

    public void exportCsv(List<Rental> rentals) throws IOException {
        Files.createDirectories(dataDirectory);
        try (BufferedWriter writer = Files.newBufferedWriter(csvFile, StandardCharsets.UTF_8,
                StandardOpenOption.CREATE, StandardOpenOption.TRUNCATE_EXISTING)) {
            writer.write("ID,Nama,Telepon,Jenis Sepeda,Jenis Rem,Harga,Lama,Satuan,Total");
            writer.newLine();
            rentals.stream().map(r -> String.join(",", csv(r.getIdRental()), csv(r.getPelanggan().getNama()),
                    csv(r.getPelanggan().getNomorTelepon()), csv(r.getJenisSepeda()), csv(r.getJenisRem()),
                    String.valueOf(r.getHargaSewa()), String.valueOf(r.getLamaSewa()), csv(r.getSatuanSewa()),
                    String.valueOf(r.hitungTotal()))).forEach(line -> {
                        try { writer.write(line); writer.newLine(); }
                        catch (IOException e) { throw new FileWriteException(e); }
                    });
        } catch (FileWriteException e) {
            throw e.getCause();
        }
    }

    public List<String> readCsvLines() throws IOException {
        try (BufferedReader reader = Files.newBufferedReader(csvFile, StandardCharsets.UTF_8)) {
            return reader.lines().collect(Collectors.toList());
        }
    }

    public Path getCsvFile() { return csvFile; }
    private String csv(String value) { return "\"" + value.replace("\"", "\"\"") + "\""; }

    private static class FileWriteException extends RuntimeException {
        FileWriteException(IOException cause) { super(cause); }
        @Override public synchronized IOException getCause() { return (IOException) super.getCause(); }
    }
}
