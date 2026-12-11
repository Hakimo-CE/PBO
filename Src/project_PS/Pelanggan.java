package project_PS;

// SUPERCLASS: pelanggan REGULER (tanpa diskon member)
public class Pelanggan {
    private String nama;
    private String noHp;

    public Pelanggan(String nama, String noHp) {
        this.nama = nama;
        this.noHp = noHp;
    }

    public String getNama() {
        return nama;
    }

    public String getNoHp() {
        return noHp;
    }

    public void setNama(String nama) {
        this.nama = nama;
    }

    public void setNoHp(String noHp) {
        this.noHp = noHp;
    }

    // Akan di-OVERRIDE oleh PelangganMember
    public String getTipe() {
        return "Reguler";
    }

    // Persen diskon khusus tipe pelanggan (reguler = 0%)
    public int getDiskonMember() {
        return 0;
    }
}