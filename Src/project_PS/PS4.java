package project_PS;

public class PS4 extends Konsol {

    public PS4(int stok) {
        super("PS4", 5000, stok);   // memanggil constructor superclass
    }

    @Override
    public String getFasilitas() {
        // super.getFasilitas() = memanggil method milik superclass
        return super.getFasilitas() + " + controller DualShock 4, Full HD";
    }

    @Override
    public int getHargaGantiKonsol() {
        return 3000000;
    }

    @Override
    public int getHargaGantiStik() {
        return 500000;
    }
}