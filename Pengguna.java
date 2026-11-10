/**
 * Superclass untuk semua pengguna DrainaseWatch (Inheritance - Pertemuan 6).
 * Atribut dibuat private dan diakses lewat getter/setter (Encapsulation - Pertemuan 4).
 */
public class Pengguna {
    private String id;
    private String nama;

    public Pengguna(String id, String nama) {
        this.id = id;
        setNama(nama);
    }

    public String getId() {
        return id;
    }

    public String getNama() {
        return nama;
    }

    // Setter dengan validasi: nama tidak boleh kosong
    public void setNama(String nama) {
        if (nama != null && !nama.trim().isEmpty()) {
            this.nama = nama.trim();
        } else {
            this.nama = "Tanpa Nama";
        }
    }

    // Akan di-override oleh subclass
    public String getPeran() {
        return "Pengguna";
    }

    public void tampilkanProfil() {
        System.out.println("Peran : " + getPeran());
        System.out.println("ID    : " + id);
        System.out.println("Nama  : " + nama);
    }
}
