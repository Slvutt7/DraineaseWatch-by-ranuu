/**
 * Subclass Pengguna: admin yang memverifikasi laporan dan menugaskan petugas.
 */
public class Admin extends Pengguna {
    private String instansi;

    public Admin(String id, String nama, String instansi) {
        super(id, nama);
        this.instansi = instansi;
    }

    public String getInstansi() {
        return instansi;
    }

    public void setInstansi(String instansi) {
        this.instansi = instansi;
    }

    @Override
    public String getPeran() {
        return "Admin";
    }

    @Override
    public void tampilkanProfil() {
        super.tampilkanProfil();
        System.out.println("Instansi: " + instansi);
    }

    // Menunggu Verifikasi -> Diverifikasi
    public boolean verifikasi(Laporan laporan) {
        if (laporan.getStatus() != Laporan.MENUNGGU) {
            return false;
        }
        laporan.setStatus(Laporan.DIVERIFIKASI);
        return true;
    }

    // Menunggu Verifikasi -> Ditolak (disertai alasan)
    public boolean tolak(Laporan laporan, String alasan) {
        if (laporan.getStatus() != Laporan.MENUNGGU) {
            return false;
        }
        laporan.setStatus(Laporan.DITOLAK);
        laporan.setCatatan("Ditolak: " + alasan);
        return true;
    }

    public boolean ubahPrioritas(Laporan laporan, int prioritas) {
        if (laporan.getStatus() == Laporan.SELESAI || laporan.getStatus() == Laporan.DITOLAK) {
            return false;
        }
        laporan.setPrioritas(prioritas);
        return true;
    }

    // Diverifikasi -> Ditugaskan
    public boolean tugaskan(Laporan laporan, Petugas petugas) {
        if (laporan.getStatus() != Laporan.DIVERIFIKASI) {
            return false;
        }
        laporan.setPetugas(petugas);
        laporan.setStatus(Laporan.DITUGASKAN);
        return true;
    }
}
