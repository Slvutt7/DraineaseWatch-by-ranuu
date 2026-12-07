# DrainaseWatch

DrainaseWatch adalah sistem monitoring dan pelaporan kondisi drainase perkotaan dengan konsep Smart City - Smart Environment, dibuat dengan Java untuk mata kuliah Pemrograman Berorientasi Objek. Masyarakat dapat melaporkan masalah seperti saluran tersumbat, saluran rusak, genangan air, atau sampah menumpuk. Laporan kemudian diverifikasi oleh admin, ditugaskan ke petugas, dan ditangani sampai selesai.

## Alur status laporan

Menunggu Verifikasi → Diverifikasi → Ditugaskan → Dalam Penanganan → Selesai (atau Ditolak)

## Versi dalam repository ini

**1. Versi terminal (`DrainaseWatch.java`)**
Menu berbasis console untuk tiga peran:
- Masyarakat: membuat laporan (dengan pratinjau), melihat riwayat, dan memantau progres.
- Admin: melihat semua laporan, memverifikasi atau menolak, mengubah prioritas, dan menugaskan petugas.
- Petugas: melihat tugas, memulai penanganan, dan menyelesaikan tugas dengan catatan.

**2. Versi GUI JavaFX (`DrainaseWatchApp.java`)**
GUI dengan tiga tab. Tab Masyarakat berisi form "Buat Laporan":
- Tahap 1: desain antarmuka dengan `VBox`, `GridPane`, `HBox`, `Label`, `TextField`, `ComboBox`, dan `Button`.
- Tahap 2: event handling dengan `setOnAction` untuk tombol Kirim Laporan dan Kosongkan.
- Tahap 3: validasi kolom kosong dan panjang deskripsi dengan pop-up `Alert`, serta `try-catch`.
- Tambahan: daftar riwayat laporan (`ListView`) yang diperbarui setiap laporan terkirim.

Tab Admin: melihat semua laporan, memverifikasi, menolak (dengan konfirmasi dan alasan), mengubah prioritas, dan menugaskan petugas.

Tab Petugas: memilih akun petugas, melihat tugas, memulai penanganan, dan menyelesaikan tugas dengan catatan.

## Konsep PBO yang diterapkan

- **Class dan Object:** `Laporan`, `Pengguna`, `Masyarakat`, `Admin`, `Petugas`.
- **Encapsulation:** atribut `private` dengan getter dan setter yang divalidasi.
- **Inheritance:** `Masyarakat`, `Admin`, dan `Petugas` mewarisi `Pengguna`.

## Struktur file

| File | Keterangan |
|---|---|
| `DrainaseWatch.java` | Main class versi terminal |
| `DrainaseWatchApp.java` | Main class versi GUI JavaFX |
| `Laporan.java` | Data dan status laporan |
| `Pengguna.java` | Superclass pengguna |
| `Masyarakat.java`, `Admin.java`, `Petugas.java` | Subclass pengguna |

## Cara menjalankan

Versi terminal:
```
javac *.java
java DrainaseWatch
```

Versi GUI membutuhkan JavaFX SDK (ganti `PATH_FX` dengan folder `lib` pada JavaFX SDK):
```
javac --module-path PATH_FX --add-modules javafx.controls *.java
java --module-path PATH_FX --add-modules javafx.controls DrainaseWatchApp
```

## Catatan pengembangan

Data laporan saat ini disimpan di memori, sehingga hilang saat program ditutup. Tahap berikutnya adalah menyimpan data ke file, melengkapi GUI untuk peran admin dan petugas, dan mengembangkannya menjadi versi web.
