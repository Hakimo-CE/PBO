package Soal_02;
// Subclass Motor (hierarchical inheritance dari Kendaraan)
public class Motor extends Kendaraan {

    public Motor() {
        super("Motor", 2000);
    }

    // Overriding: total biaya = tarif x lama parkir
    @Override
    public int hitungBiaya(int jam) {
        return tarifPerJam * jam;
    }
}
