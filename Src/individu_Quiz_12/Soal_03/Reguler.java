package Soal_03;
// Hierarchical inheritance: Reguler mewarisi Pengiriman
public class Reguler extends Pengiriman {

    public Reguler() {
        super("Reguler", 10000, 0);
    }

    @Override
    public int hitungBiaya(int berat) throws Exception {
        return super.hitungBiaya(berat) + biayaTambahan;   // tambahan Rp0
    }
}