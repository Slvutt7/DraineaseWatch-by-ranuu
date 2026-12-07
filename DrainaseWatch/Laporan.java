/**
 * Data satu laporan drainase. Semua atribut private (Encapsulation),
 * perubahan data hanya lewat getter/setter yang sudah divalidasi.
 */
public class Laporan {
    // Indeks status mengikuti alur: dibuat -> verifikasi -> tugas -> penanganan -> selesai
    public static final int MENUNGGU = 0;
    public static final int DIVERIFIKASI = 1;
    public static final int DITUGASKAN = 2;
    public static final int DALAM_PENANGANAN = 3;
    public static final int SELESAI = 4;
    public static final int DITOLAK = 5;

    public static final String[] STATUS = {
        "Menunggu Verifikasi", "Diverifikasi", "Ditugaskan",
        "Dalam Penanganan", "Selesai", "Ditolak"
    };
    public static final String[] KATEGORI = {
        "Drainase tersumbat", "Saluran rusak", "Genangan air", "Sampah menumpuk"
    };
    public static final String[] PRIORITAS = {"Rendah", "Sedang", "Tinggi"};

    private static int counter = 1;

    private String id;
    private String judul;
    private int kategori;
    private String deskripsi;
    private String lokasi;
    private String pelapor;
    private int status;
    private int prioritas;
    private Petugas petugas;
    private String catatan;

    public Laporan(String judul, int kategori, String deskripsi, String lokasi, String pelapor) {
        this.id = String.format("DW-%03d", counter++);
        this.judul = judul;
        setKategori(kategori);
        this.deskripsi = deskripsi;
        this.lokasi = lokasi;
        this.pelapor = pelapor;
        this.status = MENUNGGU;
        this.prioritas = 1; // Sedang
        this.catatan = "-";
    }

    public String getId() { return id; }
    public String getJudul() { return judul; }
    public int getKategori() { return kategori; }
    public String getDeskripsi() { return deskripsi; }
    public String getLokasi() { return lokasi; }
    public String getPelapor() { return pelapor; }
    public int getStatus() { return status; }
    public int getPrioritas() { return prioritas; }
    public Petugas getPetugas() { return petugas; }
    public String getCatatan() { return catatan; }

    public String getNamaKategori() { return KATEGORI[kategori]; }
    public String getNamaStatus() { return STATUS[status]; }
    public String getNamaPrioritas() { return PRIORITAS[prioritas]; }

    public void setKategori(int kategori) {
        this.kategori = (kategori >= 0 && kategori < KATEGORI.length) ? kategori : 0;
    }

    public void setStatus(int status) {
        if (status >= 0 && status < STATUS.length) {
            this.status = status;
        }
    }

    public void setPrioritas(int prioritas) {
        if (prioritas >= 0 && prioritas < PRIORITAS.length) {
            this.prioritas = prioritas;
        }
    }

    public void setPetugas(Petugas petugas) { this.petugas = petugas; }
    public void setCatatan(String catatan) { this.catatan = catatan; }

    public void tampilkanRingkas() {
        System.out.printf("%-7s | %-38s | %-19s | %-18s | %s%n",
                id, judul, getNamaKategori(), getNamaStatus(), getNamaPrioritas());
    }

    public void tampilkanDetail() {
        System.out.println("ID         : " + id);
        System.out.println("Judul      : " + judul);
        System.out.println("Kategori   : " + getNamaKategori());
        System.out.println("Deskripsi  : " + deskripsi);
        System.out.println("Lokasi     : " + lokasi);
        System.out.println("Pelapor    : " + pelapor);
        System.out.println("Prioritas  : " + getNamaPrioritas());
        System.out.println("Petugas    : " + (petugas == null ? "Belum ditugaskan" : petugas.getNama()));
        System.out.println("Catatan    : " + catatan);
        System.out.println("Progres    :");
        tampilkanTracker();
    }

    // Progress tracker sederhana di terminal: [v] selesai, [>] tahap saat ini
    public void tampilkanTracker() {
        if (status == DITOLAK) {
            System.out.println("  [x] Ditolak");
            return;
        }
        for (int i = 0; i <= SELESAI; i++) {
            String tanda = (i < status || status == SELESAI) ? "[v]" : (i == status ? "[>]" : "[ ]");
            System.out.println("  " + tanda + " " + STATUS[i]);
        }
    }

    // Dipakai ListView JavaFX untuk menampilkan satu baris ringkasan laporan
    @Override
    public String toString() {
        return id + " | " + judul + " | " + getNamaKategori() + " | " + getNamaStatus()
                + " | Prioritas " + getNamaPrioritas();
    }
}
