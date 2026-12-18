package project_PS;

// [PERTEMUAN 1 - Intro OOP] Konsol adalah CLASS (cetakan). Objeknya dibuat dengan "new" di Main.java
// [PERTEMUAN 8-9 - Inheritance] Konsol = SUPERCLASS (kelas induk), diwarisi oleh PS4 dan PS5
public class Konsol {
    // [PERTEMUAN 2 - Tipe Data & Variabel] String dan int, "final" = nilainya tidak bisa diubah
    // [PERTEMUAN 8-9 - Inheritance] protected: bisa diakses subclass (PS4 & PS5)
    protected final String jenis;
    // [PERTEMUAN 5-6 - Encapsulation] private: data disembunyikan, hanya bisa lewat getter/method
    private final int hargaSewa;
    private int stok;

    // [PERTEMUAN 1 - Intro OOP] Constructor: dipanggil otomatis saat objek dibuat
    public Konsol(String jenis, int hargaSewa, int stok) {
        this.jenis = jenis;
        this.hargaSewa = hargaSewa;
        this.stok = stok;
    }

    // [PERTEMUAN 5-6 - Encapsulation] Getter: cara resmi membaca data private
    public String getJenis() {
        return jenis;
    }

    public int getHargaSewa() {
        return hargaSewa;
    }

    public int getStok() {
        return stok;
    }

    // [PERTEMUAN 4 - Function & Parameter] method tanpa return (void)
    // [PERTEMUAN 3 - Control Statement] if: stok hanya dikurangi kalau masih ada
    public void kurangiStok() {
        if (stok > 0) {
            stok--;
        }
    }

    // [PERTEMUAN 10 - Polymorphism] method ini di-OVERRIDE oleh PS4 & PS5, hasilnya beda tergantung objek aslinya
    public String getFasilitas() {
        return "Konsol standar";
    }

    // [PERTEMUAN 8-9 - Inheritance] dipakai bersama oleh PS4 dan PS5 tanpa ditulis ulang (reuse kode)
    // [PERTEMUAN 4 - Function & Parameter] method dengan nilai balik (return String)
    public String getInfo() {
        return jenis + " - Rp" + hargaSewa + "/jam (Stok: " + stok + ")";
    }

    // ===== FITUR KOMPENSASI KERUSAKAN =====
    // [PERTEMUAN 10 - Polymorphism] di-OVERRIDE oleh PS4 & PS5 (harga PS4 dan PS5 berbeda)
    // Biaya ganti rugi jika KONSOL-nya rusak
    public int getHargaGantiKonsol() {
        return 2000000;
    }

    // [PERTEMUAN 10 - Polymorphism] di-OVERRIDE oleh PS4 & PS5
    // Biaya ganti rugi jika STIK-nya rusak
    public int getHargaGantiStik() {
        return 300000;
    }
}