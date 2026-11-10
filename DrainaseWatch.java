import java.util.ArrayList;
import java.util.Scanner;


public class DrainaseWatch {
    static ArrayList<Laporan> daftarLaporan = new ArrayList<>();
    static Petugas[] daftarPetugas;

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Instansiasi object pengguna (Class dan Object - Pertemuan 3)
        Masyarakat warga = new Masyarakat("M-001", "Rina Aprilia", "081234567890");
        Admin admin = new Admin("A-001", "Hendra Wijaya", "Dinas PUPR Kota Bandar Lampung");
        daftarPetugas = new Petugas[] {
            new Petugas("P-001", "Budi Santoso", "Kedaton"),
            new Petugas("P-002", "Agus Prasetyo", "Sukarame"),
            new Petugas("P-003", "Dewi Lestari", "Teluk Betung")
        };
        isiDataContoh(warga, admin);

        System.out.println("=====================================");
        System.out.println("  DRAINASEWATCH - Kota Bandar Lampung");
        System.out.println("  Pelaporan dan monitoring drainase");
        System.out.println("=====================================");

        boolean jalan = true;
        while (jalan) {
            System.out.println("\nMasuk sebagai:");
            System.out.println("1. Masyarakat");
            System.out.println("2. Admin");
            System.out.println("3. Petugas");
            System.out.println("0. Keluar");
            int pilih = bacaAngka(input, "Pilihan: ");

            switch (pilih) {
                case 1:
                    menuMasyarakat(input, warga);
                    break;
                case 2:
                    menuAdmin(input, admin);
                    break;
                case 3:
                    menuPetugas(input);
                    break;
                case 0:
                    jalan = false;
                    System.out.println("Terima kasih telah menggunakan DrainaseWatch.");
                    break;
                default:
                    System.out.println("Pilihan tidak tersedia.");
            }
        }
        input.close();
    }

    // ---------- Menu Masyarakat ----------
    static void menuMasyarakat(Scanner input, Masyarakat warga) {
        boolean aktif = true;
        while (aktif) {
            System.out.println("\n--- Menu Masyarakat: " + warga.getNama() + " ---");
            System.out.println("1. Buat laporan");
            System.out.println("2. Riwayat laporan saya");
            System.out.println("3. Lihat progres laporan");
            System.out.println("0. Kembali");
            int pilih = bacaAngka(input, "Pilihan: ");

            switch (pilih) {
                case 1:
                    buatLaporan(input, warga);
                    break;
                case 2:
                    int jumlah = 0;
                    for (Laporan l : daftarLaporan) {
                        if (l.getPelapor().equals(warga.getNama())) {
                            l.tampilkanRingkas();
                            jumlah++;
                        }
                    }
                    if (jumlah == 0) {
                        System.out.println("Belum ada laporan. Pilih menu 1 untuk membuat laporan pertama.");
                    }
                    break;
                case 3:
                    Laporan l = cariLaporan(bacaTeks(input, "Masukkan ID laporan (contoh DW-001): "));
                    if (l != null && l.getPelapor().equals(warga.getNama())) {
                        l.tampilkanDetail();
                    } else {
                        System.out.println("Laporan tidak ditemukan di riwayat Anda.");
                    }
                    break;
                case 0:
                    aktif = false;
                    break;
                default:
                    System.out.println("Pilihan tidak tersedia.");
            }
        }
    }

    static void buatLaporan(Scanner input, Masyarakat warga) {
        System.out.println("\n== Buat Laporan Baru ==");
        String judul = bacaTeks(input, "Judul laporan : ");

        System.out.println("Kategori masalah:");
        for (int i = 0; i < Laporan.KATEGORI.length; i++) {
            System.out.println((i + 1) + ". " + Laporan.KATEGORI[i]);
        }
        int kategori;
        do {
            kategori = bacaAngka(input, "Pilih kategori (1-" + Laporan.KATEGORI.length + "): ");
        } while (kategori < 1 || kategori > Laporan.KATEGORI.length);

        String deskripsi = bacaTeks(input, "Deskripsi     : ");
        String lokasi = bacaTeks(input, "Lokasi        : ");

        System.out.println("\n-- Pratinjau laporan --");
        System.out.println("Judul    : " + judul);
        System.out.println("Kategori : " + Laporan.KATEGORI[kategori - 1]);
        System.out.println("Deskripsi: " + deskripsi);
        System.out.println("Lokasi   : " + lokasi);
        String yakin = bacaTeks(input, "Kirim laporan ini? (y/n): ");

        if (yakin.equalsIgnoreCase("y")) {
            Laporan baru = warga.buatLaporan(judul, kategori - 1, deskripsi, lokasi);
            daftarLaporan.add(baru);
            System.out.println("Laporan berhasil dikirim dengan ID " + baru.getId()
                    + ". Status: " + baru.getNamaStatus());
        } else {
            System.out.println("Laporan dibatalkan.");
        }
    }

    // ---------- Menu Admin ----------
    static void menuAdmin(Scanner input, Admin admin) {
        boolean aktif = true;
        while (aktif) {
            System.out.println("\n--- Menu Admin: " + admin.getNama() + " ---");
            System.out.println("1. Lihat semua laporan");
            System.out.println("2. Verifikasi atau tolak laporan");
            System.out.println("3. Ubah prioritas laporan");
            System.out.println("4. Tugaskan laporan ke petugas");
            System.out.println("0. Kembali");
            int pilih = bacaAngka(input, "Pilihan: ");

            switch (pilih) {
                case 1:
                    tampilkanDaftar(Laporan.MENUNGGU, -1);
                    break;
                case 2:
                    verifikasiLaporan(input, admin);
                    break;
                case 3:
                    ubahPrioritas(input, admin);
                    break;
                case 4:
                    tugaskanLaporan(input, admin);
                    break;
                case 0:
                    aktif = false;
                    break;
                default:
                    System.out.println("Pilihan tidak tersedia.");
            }
        }
    }

    static void verifikasiLaporan(Scanner input, Admin admin) {
        System.out.println("\nLaporan menunggu verifikasi:");
        if (!tampilkanDaftar(Laporan.MENUNGGU, Laporan.MENUNGGU)) {
            return;
        }
        Laporan l = cariLaporan(bacaTeks(input, "ID laporan: "));
        if (l == null || l.getStatus() != Laporan.MENUNGGU) {
            System.out.println("Laporan tidak ditemukan atau sudah diproses.");
            return;
        }
        l.tampilkanDetail();
        System.out.println("1. Verifikasi");
        System.out.println("2. Tolak");
        System.out.println("0. Batal");
        int pilih = bacaAngka(input, "Pilihan: ");

        if (pilih == 1) {
            admin.verifikasi(l);
            System.out.println("Laporan " + l.getId() + " diverifikasi.");
        } else if (pilih == 2) {
            String alasan = bacaTeks(input, "Alasan penolakan: ");
            String yakin = bacaTeks(input, "Yakin menolak laporan ini? (y/n): ");
            if (yakin.equalsIgnoreCase("y")) {
                admin.tolak(l, alasan);
                System.out.println("Laporan " + l.getId() + " ditolak.");
            } else {
                System.out.println("Penolakan dibatalkan.");
            }
        } else {
            System.out.println("Dibatalkan.");
        }
    }

    static void ubahPrioritas(Scanner input, Admin admin) {
        Laporan l = cariLaporan(bacaTeks(input, "ID laporan: "));
        if (l == null) {
            System.out.println("Laporan tidak ditemukan.");
            return;
        }
        System.out.println("Prioritas saat ini: " + l.getNamaPrioritas());
        for (int i = 0; i < Laporan.PRIORITAS.length; i++) {
            System.out.println((i + 1) + ". " + Laporan.PRIORITAS[i]);
        }
        int p = bacaAngka(input, "Prioritas baru (1-3): ");
        if (p >= 1 && p <= 3 && admin.ubahPrioritas(l, p - 1)) {
            System.out.println("Prioritas diubah menjadi " + l.getNamaPrioritas() + ".");
        } else {
            System.out.println("Prioritas tidak dapat diubah (pilihan tidak valid atau laporan sudah selesai/ditolak).");
        }
    }

    static void tugaskanLaporan(Scanner input, Admin admin) {
        System.out.println("\nLaporan siap ditugaskan:");
        if (!tampilkanDaftar(Laporan.DIVERIFIKASI, Laporan.DIVERIFIKASI)) {
            return;
        }
        Laporan l = cariLaporan(bacaTeks(input, "ID laporan: "));
        if (l == null || l.getStatus() != Laporan.DIVERIFIKASI) {
            System.out.println("Laporan tidak ditemukan atau belum berstatus Diverifikasi.");
            return;
        }
        System.out.println("Petugas tersedia:");
        for (int i = 0; i < daftarPetugas.length; i++) {
            System.out.println((i + 1) + ". " + daftarPetugas[i].getNama()
                    + " (wilayah " + daftarPetugas[i].getWilayahTugas() + ")");
        }
        int p = bacaAngka(input, "Pilih petugas: ");
        if (p >= 1 && p <= daftarPetugas.length) {
            admin.tugaskan(l, daftarPetugas[p - 1]);
            System.out.println("Laporan " + l.getId() + " ditugaskan ke " + daftarPetugas[p - 1].getNama() + ".");
        } else {
            System.out.println("Petugas tidak valid.");
        }
    }

    // ---------- Menu Petugas ----------
    static void menuPetugas(Scanner input) {
        System.out.println("\nPilih akun petugas:");
        for (int i = 0; i < daftarPetugas.length; i++) {
            System.out.println((i + 1) + ". " + daftarPetugas[i].getNama());
        }
        int p = bacaAngka(input, "Pilihan: ");
        if (p < 1 || p > daftarPetugas.length) {
            System.out.println("Akun tidak valid.");
            return;
        }
        Petugas petugas = daftarPetugas[p - 1];

        boolean aktif = true;
        while (aktif) {
            System.out.println("\n--- Menu Petugas: " + petugas.getNama() + " ---");
            System.out.println("1. Lihat tugas saya");
            System.out.println("2. Mulai penanganan");
            System.out.println("3. Selesaikan tugas");
            System.out.println("0. Kembali");
            int pilih = bacaAngka(input, "Pilihan: ");

            switch (pilih) {
                case 1:
                    int jumlah = 0;
                    for (Laporan l : daftarLaporan) {
                        if (l.getPetugas() == petugas) {
                            l.tampilkanRingkas();
                            jumlah++;
                        }
                    }
                    if (jumlah == 0) {
                        System.out.println("Belum ada tugas untuk Anda.");
                    }
                    System.out.println("Total tugas selesai: " + petugas.getTugasSelesai());
                    break;
                case 2:
                    Laporan mulai = cariLaporan(bacaTeks(input, "ID laporan: "));
                    if (mulai != null && petugas.mulaiPenanganan(mulai)) {
                        System.out.println("Status laporan " + mulai.getId() + " menjadi Dalam Penanganan.");
                    } else {
                        System.out.println("Gagal: laporan bukan tugas Anda atau belum berstatus Ditugaskan.");
                    }
                    break;
                case 3:
                    Laporan selesai = cariLaporan(bacaTeks(input, "ID laporan: "));
                    if (selesai != null && selesai.getPetugas() == petugas
                            && selesai.getStatus() == Laporan.DALAM_PENANGANAN) {
                        String catatan = bacaTeks(input, "Catatan hasil penanganan: ");
                        petugas.selesaikan(selesai, catatan);
                        System.out.println("Laporan " + selesai.getId() + " selesai ditangani.");
                    } else {
                        System.out.println("Gagal: laporan bukan tugas Anda atau belum berstatus Dalam Penanganan.");
                    }
                    break;
                case 0:
                    aktif = false;
                    break;
                default:
                    System.out.println("Pilihan tidak tersedia.");
            }
        }
    }

    // ---------- Fungsi bantu ----------
    // Menampilkan laporan dengan status dari "dari" sampai "sampai"; sampai = -1 berarti semua
    static boolean tampilkanDaftar(int dari, int sampai) {
        int jumlah = 0;
        for (Laporan l : daftarLaporan) {
            boolean cocok = (sampai == -1) || (l.getStatus() >= dari && l.getStatus() <= sampai);
            if (cocok) {
                l.tampilkanRingkas();
                jumlah++;
            }
        }
        if (jumlah == 0) {
            System.out.println("Tidak ada laporan pada daftar ini.");
        }
        return jumlah > 0;
    }

    static Laporan cariLaporan(String id) {
        for (Laporan l : daftarLaporan) {
            if (l.getId().equalsIgnoreCase(id)) {
                return l;
            }
        }
        return null;
    }

    static int bacaAngka(Scanner input, String prompt) {
        while (true) {
            System.out.print(prompt);
            String teks = input.nextLine().trim();
            try {
                return Integer.parseInt(teks);
            } catch (NumberFormatException e) {
                System.out.println("Input harus berupa angka.");
            }
        }
    }

    static String bacaTeks(Scanner input, String prompt) {
        while (true) {
            System.out.print(prompt);
            String teks = input.nextLine().trim();
            if (!teks.isEmpty()) {
                return teks;
            }
            System.out.println("Isian tidak boleh kosong.");
        }
    }

    static void isiDataContoh(Masyarakat warga, Admin admin) {
        Laporan l1 = warga.buatLaporan("Selokan Jl. Teuku Umar tersumbat sampah plastik", 0,
                "Aliran air terhenti dan berbau sejak tiga hari lalu.", "Jl. Teuku Umar, Kedaton");
        Laporan l2 = warga.buatLaporan("Tutup gorong-gorong pecah di Jl. Soekarno-Hatta", 1,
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
}
