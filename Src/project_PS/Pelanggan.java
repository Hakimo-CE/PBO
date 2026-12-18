package project_PS;

// [PERTEMUAN 1 - Intro OOP] class Pelanggan
// [PERTEMUAN 8-9 - Inheritance] SUPERCLASS: pelanggan REGULER, diwarisi oleh PelangganMember
public class Pelanggan {
    // [PERTEMUAN 5-6 - Encapsulation] atribut private, diakses lewat getter & setter
    private String nama;
    private String noHp;

    public Pelanggan(String nama, String noHp) {
        this.nama = nama;
        this.noHp = noHp;
    }

    // [PERTEMUAN 5-6 - Encapsulation] GETTER (baca data)
    public String getNama() {
        return nama;
    }

    public String getNoHp() {
        return noHp;
    }

    // [PERTEMUAN 5-6 - Encapsulation] SETTER (ubah data)
    public void setNama(String nama) {
        this.nama = nama;
    }

    public void setNoHp(String noHp) {
        this.noHp = noHp;
    }

    // [PERTEMUAN 10 - Polymorphism] di-OVERRIDE oleh PelangganMember
    public String getTipe() {
        return "Reguler";
    }

    // [PERTEMUAN 10 - Polymorphism] di-OVERRIDE oleh PelangganMember
    // Persen diskon khusus tipe pelanggan (reguler = 0%)
    public int getDiskonMember() {
        return 0;
    }
}