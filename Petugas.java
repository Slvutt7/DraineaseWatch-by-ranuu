/**
 * Subclass Pengguna: petugas lapangan yang menangani laporan.
 */
public class Petugas extends Pengguna {
    private String wilayahTugas;
    private int tugasSelesai;

    public Petugas(String id, String nama, String wilayahTugas) {
        super(id, nama);
        this.wilayahTugas = wilayahTugas;
        this.tugasSelesai = 0;
    }

    public String getWilayahTugas() {
        return wilayahTugas;
    }

    public void setWilayahTugas(String wilayahTugas) {
        this.wilayahTugas = wilayahTugas;
    }

    public int getTugasSelesai() {
        return tugasSelesai;
    }

    @Override
    public String getPeran() {
        return "Petugas";
    }

    @Override
    public void tampilkanProfil() {
        super.tampilkanProfil();
        System.out.println("Wilayah: " + wilayahTugas);
        System.out.println("Tugas selesai: " + tugasSelesai);
    }

    // Ditugaskan -> Dalam Penanganan
    public boolean mulaiPenanganan(Laporan laporan) {
        if (laporan.getPetugas() != this || laporan.getStatus() != Laporan.DITUGASKAN) {
            return false;
        }
        laporan.setStatus(Laporan.DALAM_PENANGANAN);
        return true;
    }

    // Dalam Penanganan -> Selesai (disertai catatan hasil penanganan)
    public boolean selesaikan(Laporan laporan, String catatan) {
        if (laporan.getPetugas() != this || laporan.getStatus() != Laporan.DALAM_PENANGANAN) {
            return false;
        }
        laporan.setStatus(Laporan.SELESAI);
        laporan.setCatatan(catatan);
        tugasSelesai++;
        return true;
    }
}
