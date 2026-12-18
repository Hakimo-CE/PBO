package Soal_02;
// Subclass Bus (hierarchical inheritance dari Kendaraan)
public class Bus extends Kendaraan {

    public Bus() {
        super("Bus", 10000);
    }

    // Overriding: total biaya = tarif x lama parkir
    @Override
    public int hitungBiaya(int jam) {
        return tarifPerJam * jam;
    }
}
