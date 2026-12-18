package project_PS;

// [PERTEMUAN 8-9 - Inheritance] SUBCLASS dari Konsol (extends) -> bersama PS4 membentuk Hierarchical Inheritance
public class PS5 extends Konsol {

    public PS5(int stok) {
        // [PERTEMUAN 8-9 - Inheritance] super(...) = memanggil constructor superclass
        super("PS5", 10000, stok);
    }

    // [PERTEMUAN 10 - Polymorphism] OVERRIDING: menimpa getFasilitas() milik Konsol
    @Override
    public String getFasilitas() {
        // [PERTEMUAN 8-9 - Inheritance] "jenis" bisa dipakai langsung karena protected di Konsol
        return super.getFasilitas() + " + controller DualSense, 4K, SSD super cepat (" + jenis + ")";
    }

    // [PERTEMUAN 10 - Polymorphism] OVERRIDING: menimpa getHargaGantiKonsol() milik Konsol
    @Override
    public int getHargaGantiKonsol() {
        return 8000000;
    }

    // [PERTEMUAN 10 - Polymorphism] OVERRIDING: menimpa getHargaGantiStik() milik Konsol
    @Override
    public int getHargaGantiStik() {
        return 1000000;
    }
}