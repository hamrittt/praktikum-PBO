package com.trackertugas;

import java.time.LocalDate;
import java.util.ArrayList;
import javafx.application.Application;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class App extends Application {
    private final ArrayList<Tugas> daftarTugas = new ArrayList<>();
    private final ObservableList<Tugas> dataTabel = FXCollections.observableArrayList();
    private final FileCsv fileCsv = new FileCsv();
    private final TableView<Tugas> tabel = new TableView<>();
    private final TextField kodeMatkulField = new TextField();
    private final TextField judulTugasField = new TextField();
    private final ComboBox<String> kategoriBox = new ComboBox<>();
    private final ComboBox<String> prioritasBox = new ComboBox<>();
    private final ComboBox<String> statusBox = new ComboBox<>();
    private final DatePicker deadlinePicker = new DatePicker();
    private final TextField pencarianField = new TextField();
    private Tugas tugasDipilih;

    @Override
    public void start(Stage stage) {
        daftarTugas.addAll(fileCsv.bacaData());
        aturTabel();
        aturForm();

        GridPane form = new GridPane();
        form.setHgap(10);
        form.setVgap(8);
        form.addRow(0, new Label("Kode Matkul"), kodeMatkulField,
                new Label("Judul Tugas"), judulTugasField);
        form.addRow(1, new Label("Kategori"), kategoriBox,
                new Label("Deadline"), deadlinePicker);
        form.addRow(2, new Label("Prioritas"), prioritasBox,
                new Label("Status"), statusBox);

        Button tambahButton = new Button("Tambah");
        Button ubahButton = new Button("Ubah");
        Button hapusButton = new Button("Hapus");
        Button resetButton = new Button("Reset");
        Button simpanButton = new Button("Simpan ke CSV");
        HBox tombol = new HBox(8, tambahButton, ubahButton, hapusButton, resetButton, simpanButton);

        pencarianField.setPromptText("Cari judul tugas atau kode matkul");
        VBox root = new VBox(12, form, tombol, pencarianField, tabel);
        root.setStyle("-fx-padding: 16;");

        tambahButton.setOnAction(event -> tambahTugas());
        ubahButton.setOnAction(event -> ubahTugas());
        hapusButton.setOnAction(event -> hapusTugas());
        resetButton.setOnAction(event -> resetForm());
        simpanButton.setOnAction(event -> simpanTugas());
        pencarianField.textProperty().addListener((observable, lama, baru) -> tampilkanData(baru));
        tabel.getSelectionModel().selectedItemProperty().addListener(
                (observable, lama, baru) -> isiForm(baru));

        tampilkanData("");
        stage.setTitle("Tracker Tugas");
        stage.setScene(new Scene(root, 1000, 520));
        stage.show();
    }

    private void aturForm() {
        kategoriBox.setItems(FXCollections.observableArrayList("Individu", "Kelompok"));
        prioritasBox.setItems(FXCollections.observableArrayList("Tinggi", "Sedang", "Rendah"));
        statusBox.setItems(FXCollections.observableArrayList("Belum Selesai", "Selesai"));
        kategoriBox.setPromptText("Pilih kategori");
        prioritasBox.setPromptText("Pilih prioritas");
        statusBox.setPromptText("Pilih status");
    }

    private void aturTabel() {
        tabel.setItems(dataTabel);
        tabel.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);
        tambahKolom("Kode Matkul", "kodeMatkul");
        tambahKolom("Judul Tugas", "judulTugas");
        tambahKolom("Kategori", "kategori");
        tambahKolom("Deadline", "deadline");
        tambahKolom("Prioritas", "prioritas");
        tambahKolom("Status", "status");
    }

    private void tambahKolom(String judul, String properti) {
        TableColumn<Tugas, String> kolom = new TableColumn<>(judul);
        kolom.setCellValueFactory(new PropertyValueFactory<>(properti));
        tabel.getColumns().add(kolom);
    }

    private void tampilkanData(String kataKunci) {
        dataTabel.clear();
        String kunci = kataKunci.trim().toLowerCase();
        for (int i = 0; i < daftarTugas.size(); i++) {
            Tugas tugas = daftarTugas.get(i);
            if (tugas.getJudulTugas().toLowerCase().contains(kunci)
                    || tugas.getKodeMatkul().toLowerCase().contains(kunci)) {
                dataTabel.add(tugas);
            }
        }
    }

    private Tugas ambilInput() {
        String kode = kodeMatkulField.getText().trim();
        String judul = judulTugasField.getText().trim();
        String kategori = kategoriBox.getValue();
        String prioritas = prioritasBox.getValue();
        String status = statusBox.getValue();
        LocalDate deadline = deadlinePicker.getValue();

        if (kode.isEmpty() || judul.isEmpty() || kategori == null || prioritas == null
                || status == null || deadline == null) {
            throw new IllegalArgumentException("Lengkapi semua data tugas.");
        }

        return new Tugas(kode, judul, kategori, deadline.toString(), prioritas, status);
    }

    private void tambahTugas() {
        try {
            daftarTugas.add(ambilInput());
            tampilkanData(pencarianField.getText());
            resetForm();
        } catch (IllegalArgumentException e) {
            tampilkanError("Input tidak valid", e.getMessage());
        }
    }

    private void ubahTugas() {
        if (tugasDipilih == null) {
            tampilkanError("Tidak ada pilihan", "Pilih baris tugas yang ingin diubah.");
            return;
        }

        try {
            Tugas input = ambilInput();
            tugasDipilih.setKodeMatkul(input.getKodeMatkul());
            tugasDipilih.setJudulTugas(input.getJudulTugas());
            tugasDipilih.setKategori(input.getKategori());
            tugasDipilih.setDeadline(input.getDeadline());
            tugasDipilih.setPrioritas(input.getPrioritas());
            tugasDipilih.setStatus(input.getStatus());
            tampilkanData(pencarianField.getText());
            resetForm();
        } catch (IllegalArgumentException e) {
            tampilkanError("Input tidak valid", e.getMessage());
        }
    }

    private void hapusTugas() {
        if (tugasDipilih == null) {
            tampilkanError("Tidak ada pilihan", "Pilih baris tugas yang ingin dihapus.");
            return;
        }
        daftarTugas.remove(tugasDipilih);
        tampilkanData(pencarianField.getText());
        resetForm();
    }

    private void simpanTugas() {
        if (!fileCsv.simpanData(daftarTugas)) {
            tampilkanError("Gagal menyimpan", "Data tugas gagal disimpan ke data_tugas.csv.");
            return;
        }
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Data tersimpan");
        alert.setHeaderText(null);
        alert.setContentText("Data tugas berhasil disimpan ke data_tugas.csv.");
        alert.showAndWait();
    }

    private void isiForm(Tugas tugas) {
        tugasDipilih = tugas;
        if (tugas == null) {
            return;
        }
        kodeMatkulField.setText(tugas.getKodeMatkul());
        judulTugasField.setText(tugas.getJudulTugas());
        pilihNilai(kategoriBox, tugas.getKategori());
        pilihNilai(prioritasBox, tugas.getPrioritas());
        pilihNilai(statusBox, tugas.getStatus());
        try {
            deadlinePicker.setValue(LocalDate.parse(tugas.getDeadline()));
        } catch (IllegalArgumentException e) {
            deadlinePicker.setValue(null);
        }
    }

    private void pilihNilai(ComboBox<String> comboBox, String nilai) {
        for (int i = 0; i < comboBox.getItems().size(); i++) {
            String pilihan = comboBox.getItems().get(i);
            if (pilihan.equalsIgnoreCase(nilai)) {
                comboBox.setValue(pilihan);
                return;
            }
        }
        comboBox.setValue(null);
    }

    private void resetForm() {
        tabel.getSelectionModel().clearSelection();
        tugasDipilih = null;
        kodeMatkulField.clear();
        judulTugasField.clear();
        kategoriBox.getSelectionModel().clearSelection();
        prioritasBox.getSelectionModel().clearSelection();
        statusBox.getSelectionModel().clearSelection();
        deadlinePicker.setValue(null);
    }

    private void tampilkanError(String judul, String pesan) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle(judul);
        alert.setHeaderText(null);
        alert.setContentText(pesan);
        alert.showAndWait();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
