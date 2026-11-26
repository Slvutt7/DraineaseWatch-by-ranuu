import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.ColumnConstraints;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.util.ArrayList;

/**
 * DrainaseWatch versi GUI (JavaFX) - Tahap 1: Desain Antarmuka, Tahap 2: Event Handling, Tahap 3: Validasi dan Alert.
 * Memakai ulang class dari tugas sebelumnya (Masyarakat dan Laporan).
 */
public class DrainaseWatchApp extends Application {

    // Object dari base code tugas sebelumnya
    private Masyarakat warga = new Masyarakat("M-001", "Rina Aprilia", "081234567890");

    // Komponen form dijadikan atribut agar bisa dipakai di Tahap 2 (event handling)
    private TextField tfJudul;
    private ComboBox<String> cbKategori;
    private TextField tfDeskripsi;
    private TextField tfLokasi;
    private Button btnKirim;
    private Button btnKosongkan;
    private Label lblPesan;

    // Tempat menyimpan laporan yang dikirim lewat GUI (sementara di memori)
    private ArrayList<Laporan> daftarLaporan = new ArrayList<>();

    @Override
    public void start(Stage stage) {
        // ----- Bagian judul -----
        Label lblApp = new Label("DrainaseWatch");
        lblApp.setStyle("-fx-font-size: 24px; -fx-font-weight: bold; -fx-text-fill: #1f5f4a;");
        Label lblSub = new Label("Buat laporan masalah drainase");
        lblSub.setStyle("-fx-text-fill: #5b6862;");
        Label lblPelapor = new Label("Pelapor: " + warga.getNama());

        // ----- Form input (GridPane: kolom kiri label, kolom kanan isian) -----
        tfJudul = new TextField();
        tfJudul.setPromptText("Contoh: Selokan depan SDN 2 tersumbat");

        cbKategori = new ComboBox<>();
        cbKategori.getItems().addAll(Laporan.KATEGORI); // kategori diambil dari class Laporan
        cbKategori.setPromptText("Pilih kategori");
        cbKategori.setMaxWidth(Double.MAX_VALUE);

        tfDeskripsi = new TextField();
        tfDeskripsi.setPromptText("Kondisi, sejak kapan, dan dampaknya");

        tfLokasi = new TextField();
        tfLokasi.setPromptText("Nama jalan atau patokan terdekat");

        GridPane form = new GridPane();
        form.setHgap(12);
        form.setVgap(12);
        form.add(new Label("Judul laporan"), 0, 0);
        form.add(tfJudul, 1, 0);
        form.add(new Label("Kategori masalah"), 0, 1);
        form.add(cbKategori, 1, 1);
        form.add(new Label("Deskripsi"), 0, 2);
        form.add(tfDeskripsi, 1, 2);
        form.add(new Label("Lokasi"), 0, 3);
        form.add(tfLokasi, 1, 3);

        ColumnConstraints kolomLabel = new ColumnConstraints();
        kolomLabel.setMinWidth(120);
        ColumnConstraints kolomIsian = new ColumnConstraints();
        kolomIsian.setHgrow(Priority.ALWAYS);
        form.getColumnConstraints().addAll(kolomLabel, kolomIsian);

        // ----- Tombol (HBox, rata kanan) -----
        btnKosongkan = new Button("Kosongkan");
        btnKirim = new Button("Kirim Laporan");
        btnKirim.setStyle("-fx-background-color: #1f5f4a; -fx-text-fill: white; -fx-font-weight: bold;");

        HBox barisTombol = new HBox(10, btnKosongkan, btnKirim);
        barisTombol.setAlignment(Pos.CENTER_RIGHT);

        // ----- Pesan hasil (diisi saat tombol diklik) -----
        lblPesan = new Label("");
        lblPesan.setWrapText(true);
        lblPesan.setStyle("-fx-text-fill: #15803d; -fx-font-weight: bold;");

        // ----- Tahap 2: hubungkan tombol dengan logika program -----
        btnKirim.setOnAction(e -> kirimLaporan());
        btnKosongkan.setOnAction(e -> {
            bersihkanIsian();
            lblPesan.setText("");
        });

        // ----- Susunan utama (VBox) -----
        VBox root = new VBox(16, lblApp, lblSub, lblPelapor, form, barisTombol, lblPesan);
        root.setPadding(new Insets(24));
        root.setStyle("-fx-background-color: white;");

        Scene scene = new Scene(root, 520, 480);
        stage.setTitle("DrainaseWatch - Buat Laporan");
        stage.setScene(scene);
        stage.show();
    }

    // Mengambil teks dari isian, memvalidasi, membuat object Laporan, lalu menampilkan hasilnya
    private void kirimLaporan() {
        String judul = tfJudul.getText().trim();
        int kategori = cbKategori.getSelectionModel().getSelectedIndex();
        String deskripsi = tfDeskripsi.getText().trim();
        String lokasi = tfLokasi.getText().trim();

        // Tahap 3: validasi kolom yang belum diisi
        String kosong = "";
        if (judul.isEmpty()) {
            kosong += "\n- Judul laporan";
        }
        if (kategori < 0) {
            kosong += "\n- Kategori masalah";
        }
        if (deskripsi.isEmpty()) {
            kosong += "\n- Deskripsi";
        }
        if (lokasi.isEmpty()) {
            kosong += "\n- Lokasi";
        }
        if (!kosong.isEmpty()) {
            lblPesan.setText("");
            tampilkanAlert(Alert.AlertType.WARNING, "Data belum lengkap",
                    "Lengkapi kolom berikut terlebih dahulu:" + kosong);
            return;
        }
        if (deskripsi.length() < 15) {
            lblPesan.setText("");
            tampilkanAlert(Alert.AlertType.WARNING, "Deskripsi terlalu singkat",
                    "Deskripsi minimal 15 karakter (saat ini " + deskripsi.length() + " karakter).");
            return;
        }

        // try-catch: jika terjadi kesalahan tak terduga, tampilkan pesan error
        try {
            Laporan baru = warga.buatLaporan(judul, kategori, deskripsi, lokasi);
            daftarLaporan.add(baru);

            lblPesan.setText("Laporan " + baru.getId() + " berhasil dikirim. Status: "
                    + baru.getNamaStatus() + ". Total laporan Anda: " + daftarLaporan.size());
            bersihkanIsian();
            tampilkanAlert(Alert.AlertType.INFORMATION, "Laporan terkirim",
                    "Nomor laporan Anda: " + baru.getId() + "\nStatus: " + baru.getNamaStatus());
        } catch (Exception ex) {
            tampilkanAlert(Alert.AlertType.ERROR, "Terjadi kesalahan",
                    "Laporan gagal dikirim: " + ex.getMessage());
        }
    }

    // Menampilkan pop-up Alert
    private void tampilkanAlert(Alert.AlertType tipe, String judul, String isi) {
        Alert alert = new Alert(tipe);
        alert.setTitle(judul);
        alert.setHeaderText(null);
        alert.setContentText(isi);
        alert.showAndWait();
    }

    private void bersihkanIsian() {
        tfJudul.clear();
        tfDeskripsi.clear();
        tfLokasi.clear();
        cbKategori.setValue(null);
    }

    public static void main(String[] args) {
        launch(args);
    }
}
