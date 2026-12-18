package project_PS;

// [PERTEMUAN 8-9 - Inheritance] SUBCLASS dari Konsol (extends) -> Hierarchical Inheritance (bersama PS5)
public class PS4 extends Konsol {

    public PS4(int stok) {
        // [PERTEMUAN 8-9 - Inheritance] super(...) = memanggil constructor superclass
        super("PS4", 5000, stok);
    }

    // [PERTEMUAN 10 - Polymorphism] OVERRIDING: menimpa getFasilitas() milik Konsol
    @Override
    public String getFasilitas() {
        // [PERTEMUAN 8-9 - Inheritance] super.getFasilitas() = memanggil method milik superclass
        return super.getFasilitas() + " + controller DualShock 4, Full HD";
    }

    // [PERTEMUAN 10 - Polymorphism] OVERRIDING: menimpa getHargaGantiKonsol() milik Konsol
    @Override
    public int getHargaGantiKonsol() {
        return 3000000;
    }

    // [PERTEMUAN 10 - Polymorphism] OVERRIDING: menimpa getHargaGantiStik() milik Konsol
    @Override
    public int getHargaGantiStik() {
        return 500000;
    }
}