/**
 * Subclass Pengguna: warga yang melaporkan masalah drainase.
 */
public class Masyarakat extends Pengguna {
    private String nomorHp;

    public Masyarakat(String id, String nama, String nomorHp) {
        super(id, nama);
        this.nomorHp = nomorHp;
    }

    public String getNomorHp() {
        return nomorHp;
    }

    public void setNomorHp(String nomorHp) {
        this.nomorHp = nomorHp;
    }

    @Override
    public String getPeran() {
        return "Masyarakat";
    }

    @Override
    public void tampilkanProfil() {
        super.tampilkanProfil();
        System.out.println("No HP : " + nomorHp);
    }

    // Masyarakat membuat laporan baru (status awal: Menunggu Verifikasi)
    public Laporan buatLaporan(String judul, int kategori, String deskripsi, String lokasi) {
        return new Laporan(judul, kategori, deskripsi, lokasi, getNama());
    }
}
