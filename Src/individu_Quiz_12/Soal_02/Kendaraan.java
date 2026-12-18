package Soal_02;
// Superclass untuk semua jenis kendaraan
public class Kendaraan {
    protected String jenisKendaraan;
    protected int tarifPerJam;

    public Kendaraan(String jenisKendaraan, int tarifPerJam) {
        this.jenisKendaraan = jenisKendaraan;
        this.tarifPerJam = tarifPerJam;
    }

    public String getJenisKendaraan() {
        return jenisKendaraan;
    }

    public int getTarifPerJam() {
        return tarifPerJam;
    }

    // Akan di-override oleh Motor, Mobil, dan Bus
    public int hitungBiaya(int jam) {
        return 0;
    }
}
