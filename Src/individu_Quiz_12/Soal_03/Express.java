package Soal_03;
// Hierarchical inheritance: Express mewarisi Pengiriman
public class Express extends Pengiriman {
    private static final int TAMBAHAN_EXPRESS = 5000;

    public Express() {
        super("Express", 20000, TAMBAHAN_EXPRESS);
    }

    // Constructor untuk subclass (ExpressPremium) yang punya nama & total tambahan sendiri
    protected Express(String namaLayanan, int totalTambahan) {
        super(namaLayanan, 20000, totalTambahan);
    }

    @Override
    public int hitungBiaya(int berat) throws Exception {
        return super.hitungBiaya(berat) + TAMBAHAN_EXPRESS;
    }
}