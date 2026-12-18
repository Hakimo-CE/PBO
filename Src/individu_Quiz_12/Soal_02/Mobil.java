package Soal_02;
// Subclass Mobil (hierarchical inheritance dari Kendaraan)
public class Mobil extends Kendaraan {

    public Mobil() {
        super("Mobil", 5000);
    }

    // Overriding: total biaya = tarif x lama parkir
    @Override
    public int hitungBiaya(int jam) {
        return tarifPerJam * jam;
    }
}
