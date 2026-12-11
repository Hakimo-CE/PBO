package project_PS;

public class PS5 extends Konsol {

    public PS5(int stok) {
        super("PS5", 10000, stok);  // memanggil constructor superclass
    }

    @Override
    public String getFasilitas() {
        // "jenis" bisa dipakai langsung karena bersifat protected di Konsol
        return super.getFasilitas() + " + controller DualSense, 4K, SSD super cepat (" + jenis + ")";
    }

    @Override
    public int getHargaGantiKonsol() {
        return 8000000;
    }

    @Override
    public int getHargaGantiStik() {
        return 1000000;
    }
}