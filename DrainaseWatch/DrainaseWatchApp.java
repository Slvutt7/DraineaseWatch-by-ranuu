import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.Tab;
import javafx.scene.control.TabPane;
import javafx.scene.control.TextField;
import javafx.scene.control.TextInputDialog;
import javafx.scene.layout.ColumnConstraints;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.util.ArrayList;
import java.util.Optional;

/**
 * DrainaseWatch versi GUI (JavaFX).
 * Tahap 1: Desain Antarmuka, Tahap 2: Event Handling, Tahap 3: Validasi dan Alert.
 * Tambahan: panel Admin dan panel Petugas, memakai ulang class dari tugas sebelumnya
 * (Masyarakat, Admin, Petugas, Laporan).
 */
public class DrainaseWatchApp extends Application {

    // ----- Object dari base code tugas sebelumnya -----
    private Masyarakat warga = new Masyarakat("M-001", "Rina Aprilia", "081234567890");
    private Masyarakat wargaLain = new Masyarakat("M-002", "Sri Wahyuni", "081298765432");
    private Admin admin = new Admin("A-001", "Hendra Wijaya", "Dinas PUPR Kota Bandar Lampung");
    private Petugas[] daftarPetugas = {
        new Petugas("P-001", "Budi Santoso", "Kedaton"),
        new Petugas("P-002", "Agus Prasetyo", "Sukarame"),
        new Petugas("P-003", "Dewi Lestari", "Teluk Betung")
    };

    // Semua laporan disimpan di sini (sementara di memori)
    private ArrayList<Laporan> daftarLaporan = new ArrayList<>();

    // ----- Komponen tab Masyarakat -----
    private TextField tfJudul;
    private ComboBox<String> cbKategori;
    private TextField tfDeskripsi;
    private TextField tfLokasi;
    private Label lblPesan;
    private ListView<Laporan> lvRiwayat;

    // ----- Komponen tab Admin -----
    private ListView<Laporan> lvAdmin;
    private Label lblDetail;
    private ComboBox<String> cbPrioritas;
    private ComboBox<String> cbPetugasAdmin;
    private Label lblPesanAdmin;

    // ----- Komponen tab Petugas -----
    private ComboBox<String> cbAkun;
    private Label lblInfoPetugas;
    private ListView<Laporan> lvTugas;
    private Label lblPesanPetugas;

    @Override
    public void start(Stage stage) {
        isiDataContoh();

        Tab tabMasyarakat = new Tab("Masyarakat", buatTabMasyarakat());
        Tab tabAdmin = new Tab("Admin", buatTabAdmin());
        Tab tabPetugas = new Tab("Petugas", buatTabPetugas());
        tabMasyarakat.setClosable(false);
        tabAdmin.setClosable(false);
        tabPetugas.setClosable(false);

        TabPane tabs = new TabPane();
        tabs.getTabs().addAll(tabMasyarakat, tabAdmin, tabPetugas);

        refreshSemua();

        stage.setTitle("DrainaseWatch");
        stage.setScene(new Scene(tabs, 640, 720));
        stage.show();
    }

    // =====================================================================
    // TAB MASYARAKAT (Tahap 1 sampai 3)
    // =====================================================================
    private VBox buatTabMasyarakat() {
        Label lblPelapor = new Label("Pelapor: " + warga.getNama());

        // Form input (GridPane: kolom kiri label, kolom kanan isian)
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

        // Tombol (HBox, rata kanan) + Tahap 2: event handling
        Button btnKosongkan = new Button("Kosongkan");
        Button btnKirim = new Button("Kirim Laporan");
        btnKirim.setStyle("-fx-background-color: #1f5f4a; -fx-text-fill: white; -fx-font-weight: bold;");
        btnKirim.setOnAction(e -> kirimLaporan());
        btnKosongkan.setOnAction(e -> {
            bersihkanIsian();
            lblPesan.setText("");
        });
        HBox barisTombol = new HBox(10, btnKosongkan, btnKirim);
        barisTombol.setAlignment(Pos.CENTER_RIGHT);

        lblPesan = new Label("");
        lblPesan.setWrapText(true);
        lblPesan.setStyle("-fx-text-fill: #15803d; -fx-font-weight: bold;");

        // Riwayat laporan milik pengguna
        Label lblRiwayat = new Label("Riwayat laporan saya");
        lblRiwayat.setStyle("-fx-font-weight: bold;");
        lvRiwayat = new ListView<>();
        lvRiwayat.setPlaceholder(new Label("Belum ada laporan. Isi form di atas untuk membuat laporan pertama."));
        lvRiwayat.setPrefHeight(150);

        return halaman(judul("Buat Laporan"), lblPelapor, form, barisTombol, lblPesan, lblRiwayat, lvRiwayat);
    }

    // Mengambil teks dari isian, memvalidasi, membuat object Laporan, lalu menampilkan hasilnya
    private void kirimLaporan() {
        String judulLaporan = tfJudul.getText().trim();
        int kategori = cbKategori.getSelectionModel().getSelectedIndex();
        String deskripsi = tfDeskripsi.getText().trim();
        String lokasi = tfLokasi.getText().trim();

        // Tahap 3: validasi kolom yang belum diisi
        String kosong = "";
        if (judulLaporan.isEmpty()) {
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
            Laporan baru = warga.buatLaporan(judulLaporan, kategori, deskripsi, lokasi);
            daftarLaporan.add(baru);

            lblPesan.setText("Laporan " + baru.getId() + " berhasil dikirim. Status: " + baru.getNamaStatus());
            bersihkanIsian();
            refreshSemua();
            tampilkanAlert(Alert.AlertType.INFORMATION, "Laporan terkirim",
                    "Nomor laporan Anda: " + baru.getId() + "\nStatus: " + baru.getNamaStatus());
        } catch (Exception ex) {
            tampilkanAlert(Alert.AlertType.ERROR, "Terjadi kesalahan",
                    "Laporan gagal dikirim: " + ex.getMessage());
        }
    }

    private void bersihkanIsian() {
        tfJudul.clear();
        tfDeskripsi.clear();
        tfLokasi.clear();
        cbKategori.setValue(null);
    }

    // =====================================================================
    // TAB ADMIN
    // =====================================================================
    private VBox buatTabAdmin() {
        Label lblAdmin = new Label("Admin: " + admin.getNama() + " (" + admin.getInstansi() + ")");

        lvAdmin = new ListView<>();
        lvAdmin.setPlaceholder(new Label("Belum ada laporan masuk."));
        lvAdmin.setPrefHeight(200);

        lblDetail = new Label("Pilih laporan pada daftar untuk melihat detail.");
        lblDetail.setWrapText(true);
        lvAdmin.getSelectionModel().selectedItemProperty()
                .addListener((obs, lama, baru) -> tampilkanDetail(baru));

        // Verifikasi atau tolak
        Button btnVerifikasi = new Button("Verifikasi");
        btnVerifikasi.setStyle("-fx-background-color: #1f5f4a; -fx-text-fill: white; -fx-font-weight: bold;");
        Button btnTolak = new Button("Tolak");
        btnTolak.setStyle("-fx-text-fill: #b91c1c;");
        HBox barisVerifikasi = new HBox(10, btnVerifikasi, btnTolak);

        // Ubah prioritas
        cbPrioritas = new ComboBox<>();
        cbPrioritas.getItems().addAll(Laporan.PRIORITAS);
        cbPrioritas.setPromptText("Pilih prioritas");
        Button btnPrioritas = new Button("Ubah Prioritas");
        HBox barisPrioritas = new HBox(10, cbPrioritas, btnPrioritas);

        // Tugaskan ke petugas
        cbPetugasAdmin = new ComboBox<>();
        for (Petugas p : daftarPetugas) {
            cbPetugasAdmin.getItems().add(p.getNama() + " (" + p.getWilayahTugas() + ")");
        }
        cbPetugasAdmin.setPromptText("Pilih petugas");
        Button btnTugaskan = new Button("Tugaskan");
        HBox barisTugaskan = new HBox(10, cbPetugasAdmin, btnTugaskan);

        lblPesanAdmin = new Label("");
        lblPesanAdmin.setWrapText(true);
        lblPesanAdmin.setStyle("-fx-text-fill: #15803d; -fx-font-weight: bold;");

        // ----- Event handling -----
        btnVerifikasi.setOnAction(e -> {
            Laporan l = ambilPilihan(lvAdmin);
            if (l == null) {
                return;
            }
            if (admin.verifikasi(l)) {
                lblPesanAdmin.setText("Laporan " + l.getId() + " diverifikasi.");
            } else {
                tampilkanAlert(Alert.AlertType.WARNING, "Tidak dapat diverifikasi",
                        "Hanya laporan berstatus Menunggu Verifikasi yang dapat diverifikasi.");
            }
            refreshSemua();
        });

        btnTolak.setOnAction(e -> {
            Laporan l = ambilPilihan(lvAdmin);
            if (l == null) {
                return;
            }
            if (l.getStatus() != Laporan.MENUNGGU) {
                tampilkanAlert(Alert.AlertType.WARNING, "Tidak dapat ditolak",
                        "Hanya laporan berstatus Menunggu Verifikasi yang dapat ditolak.");
                return;
            }
            // Konfirmasi sebelum tindakan penting
            Alert konfirmasi = new Alert(Alert.AlertType.CONFIRMATION,
                    "Tolak laporan " + l.getId() + "?", ButtonType.YES, ButtonType.NO);
            konfirmasi.setTitle("Konfirmasi penolakan");
            konfirmasi.setHeaderText(null);
            Optional<ButtonType> jawaban = konfirmasi.showAndWait();
            if (jawaban.isPresent() && jawaban.get() == ButtonType.YES) {
                String alasan = mintaTeks("Alasan penolakan", "Tulis alasan penolakan:");
                if (alasan == null || alasan.trim().isEmpty()) {
                    tampilkanAlert(Alert.AlertType.WARNING, "Alasan wajib diisi",
                            "Penolakan dibatalkan karena alasan kosong.");
                    return;
                }
                admin.tolak(l, alasan.trim());
                lblPesanAdmin.setText("Laporan " + l.getId() + " ditolak.");
                refreshSemua();
            }
        });

        btnPrioritas.setOnAction(e -> {
            Laporan l = ambilPilihan(lvAdmin);
            if (l == null) {
                return;
            }
            int indeks = cbPrioritas.getSelectionModel().getSelectedIndex();
            if (indeks < 0) {
                tampilkanAlert(Alert.AlertType.WARNING, "Prioritas belum dipilih", "Pilih prioritas terlebih dahulu.");
                return;
            }
            if (admin.ubahPrioritas(l, indeks)) {
                lblPesanAdmin.setText("Prioritas " + l.getId() + " diubah menjadi " + l.getNamaPrioritas() + ".");
            } else {
                tampilkanAlert(Alert.AlertType.WARNING, "Tidak dapat diubah",
                        "Prioritas laporan yang sudah selesai atau ditolak tidak dapat diubah.");
            }
            refreshSemua();
        });

        btnTugaskan.setOnAction(e -> {
            Laporan l = ambilPilihan(lvAdmin);
            if (l == null) {
                return;
            }
            int indeks = cbPetugasAdmin.getSelectionModel().getSelectedIndex();
            if (indeks < 0) {
                tampilkanAlert(Alert.AlertType.WARNING, "Petugas belum dipilih", "Pilih petugas terlebih dahulu.");
                return;
            }
            if (admin.tugaskan(l, daftarPetugas[indeks])) {
                lblPesanAdmin.setText("Laporan " + l.getId() + " ditugaskan ke " + daftarPetugas[indeks].getNama() + ".");
            } else {
                tampilkanAlert(Alert.AlertType.WARNING, "Tidak dapat ditugaskan",
                        "Laporan harus berstatus Diverifikasi sebelum ditugaskan.");
            }
            refreshSemua();
        });

        return halaman(judul("Manajemen Laporan"), lblAdmin, lvAdmin, lblDetail,
                barisVerifikasi, barisPrioritas, barisTugaskan, lblPesanAdmin);
    }

    private void tampilkanDetail(Laporan l) {
        if (l == null) {
            lblDetail.setText("Pilih laporan pada daftar untuk melihat detail.");
            return;
        }
        lblDetail.setText("Pelapor: " + l.getPelapor()
                + "\nLokasi: " + l.getLokasi()
                + "\nDeskripsi: " + l.getDeskripsi()
                + "\nPetugas: " + (l.getPetugas() == null ? "Belum ditugaskan" : l.getPetugas().getNama())
                + "\nCatatan: " + l.getCatatan());
    }

    // =====================================================================
    // TAB PETUGAS
    // =====================================================================
    private VBox buatTabPetugas() {
        cbAkun = new ComboBox<>();
        for (Petugas p : daftarPetugas) {
            cbAkun.getItems().add(p.getNama());
        }
        cbAkun.getSelectionModel().selectFirst();
        cbAkun.setOnAction(e -> {
            lblPesanPetugas.setText("");
            refreshSemua();
        });
        HBox barisAkun = new HBox(10, new Label("Masuk sebagai petugas:"), cbAkun);
        barisAkun.setAlignment(Pos.CENTER_LEFT);

        lblInfoPetugas = new Label("");

        lvTugas = new ListView<>();
        lvTugas.setPlaceholder(new Label("Belum ada tugas untuk Anda."));
        lvTugas.setPrefHeight(260);

        Button btnMulai = new Button("Mulai Penanganan");
        Button btnSelesai = new Button("Selesaikan Tugas");
        btnSelesai.setStyle("-fx-background-color: #1f5f4a; -fx-text-fill: white; -fx-font-weight: bold;");
        HBox barisTombol = new HBox(10, btnMulai, btnSelesai);

        lblPesanPetugas = new Label("");
        lblPesanPetugas.setWrapText(true);
        lblPesanPetugas.setStyle("-fx-text-fill: #15803d; -fx-font-weight: bold;");

        btnMulai.setOnAction(e -> {
            Laporan l = ambilPilihan(lvTugas);
            if (l == null) {
                return;
            }
            if (akunAktif().mulaiPenanganan(l)) {
                lblPesanPetugas.setText("Laporan " + l.getId() + " kini Dalam Penanganan.");
            } else {
                tampilkanAlert(Alert.AlertType.WARNING, "Tidak dapat dimulai",
                        "Laporan harus berstatus Ditugaskan dan menjadi tugas Anda.");
            }
            refreshSemua();
        });

        btnSelesai.setOnAction(e -> {
            Laporan l = ambilPilihan(lvTugas);
            if (l == null) {
                return;
            }
            if (l.getStatus() != Laporan.DALAM_PENANGANAN) {
                tampilkanAlert(Alert.AlertType.WARNING, "Tidak dapat diselesaikan",
                        "Laporan harus berstatus Dalam Penanganan terlebih dahulu.");
                return;
            }
            String catatan = mintaTeks("Catatan hasil penanganan", "Apa yang sudah dikerjakan?");
            if (catatan == null || catatan.trim().isEmpty()) {
                tampilkanAlert(Alert.AlertType.WARNING, "Catatan wajib diisi",
                        "Tugas belum diselesaikan karena catatan kosong.");
                return;
            }
            if (akunAktif().selesaikan(l, catatan.trim())) {
                lblPesanPetugas.setText("Laporan " + l.getId() + " selesai ditangani.");
            }
            refreshSemua();
        });

        return halaman(judul("Tugas Petugas"), barisAkun, lblInfoPetugas, lvTugas, barisTombol, lblPesanPetugas);
    }

    private Petugas akunAktif() {
        int indeks = cbAkun.getSelectionModel().getSelectedIndex();
        return daftarPetugas[Math.max(indeks, 0)];
    }

    // =====================================================================
    // FUNGSI BANTU
    // =====================================================================
    // Memuat ulang semua daftar agar tampilan sesuai data terbaru
    private void refreshSemua() {
        ArrayList<Laporan> milikWarga = new ArrayList<>();
        ArrayList<Laporan> semua = new ArrayList<>();
        ArrayList<Laporan> tugas = new ArrayList<>();
        Petugas aktif = akunAktif();

        for (int i = daftarLaporan.size() - 1; i >= 0; i--) { // terbaru di atas
            Laporan l = daftarLaporan.get(i);
            semua.add(l);
            if (l.getPelapor().equals(warga.getNama())) {
                milikWarga.add(l);
            }
            if (l.getPetugas() == aktif) {
                tugas.add(l);
            }
        }

        lvRiwayat.getItems().setAll(milikWarga);

        Laporan dipilihAdmin = lvAdmin.getSelectionModel().getSelectedItem();
        lvAdmin.getItems().setAll(semua);
        if (dipilihAdmin != null) {
            lvAdmin.getSelectionModel().select(dipilihAdmin);
        }

        Laporan dipilihTugas = lvTugas.getSelectionModel().getSelectedItem();
        lvTugas.getItems().setAll(tugas);
        if (dipilihTugas != null) {
            lvTugas.getSelectionModel().select(dipilihTugas);
        }
        lblInfoPetugas.setText("Wilayah tugas: " + aktif.getWilayahTugas()
                + "  |  Tugas selesai: " + aktif.getTugasSelesai());
    }

    private Laporan ambilPilihan(ListView<Laporan> daftar) {
        Laporan l = daftar.getSelectionModel().getSelectedItem();
        if (l == null) {
            tampilkanAlert(Alert.AlertType.WARNING, "Belum ada laporan dipilih",
                    "Pilih salah satu laporan pada daftar terlebih dahulu.");
        }
        return l;
    }

    private String mintaTeks(String judulDialog, String pertanyaan) {
        TextInputDialog dialog = new TextInputDialog();
        dialog.setTitle(judulDialog);
        dialog.setHeaderText(null);
        dialog.setContentText(pertanyaan);
        Optional<String> hasil = dialog.showAndWait();
        return hasil.orElse(null);
    }

    private void tampilkanAlert(Alert.AlertType tipe, String judulAlert, String isi) {
        Alert alert = new Alert(tipe);
        alert.setTitle(judulAlert);
        alert.setHeaderText(null);
        alert.setContentText(isi);
        alert.showAndWait();
    }

    private Label judul(String teks) {
        Label label = new Label(teks);
        label.setStyle("-fx-font-size: 22px; -fx-font-weight: bold; -fx-text-fill: #1f5f4a;");
        return label;
    }

    private VBox halaman(Node... isi) {
        VBox kotak = new VBox(14, isi);
        kotak.setPadding(new Insets(24));
        kotak.setStyle("-fx-background-color: white;");
        return kotak;
    }

    // Data contoh agar panel Admin dan Petugas langsung punya isi
    private void isiDataContoh() {
        Laporan l1 = wargaLain.buatLaporan("Selokan Jl. Teuku Umar tersumbat sampah plastik", 0,
                "Aliran air terhenti dan berbau sejak tiga hari lalu.", "Jl. Teuku Umar, Kedaton");
        Laporan l2 = wargaLain.buatLaporan("Tutup gorong-gorong pecah di Jl. Soekarno-Hatta", 1,
                "Tutup beton pecah dan membahayakan pengendara.", "Jl. Soekarno-Hatta, Rajabasa");
        Laporan l3 = warga.buatLaporan("Genangan setinggi lutut di Jl. Imam Bonjol", 2,
                "Air tidak surut setelah hujan deras.", "Jl. Imam Bonjol, Tanjung Karang Pusat");
        daftarLaporan.add(l1);
        daftarLaporan.add(l2);
        daftarLaporan.add(l3);

        admin.verifikasi(l2);
        admin.verifikasi(l3);
        admin.ubahPrioritas(l3, 2);
        admin.tugaskan(l3, daftarPetugas[0]);
    }

    public static void main(String[] args) {
        launch(args);
    }
}
