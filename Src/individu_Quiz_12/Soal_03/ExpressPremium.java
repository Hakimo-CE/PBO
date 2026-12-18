package Soal_03;
// Multilevel inheritance: Pengiriman -> Express -> ExpressPremium
public class ExpressPremium extends Express {
    private static final int TAMBAHAN_PREMIUM = 10000;

    public ExpressPremium() {
        super("Express Premium", 5000 + TAMBAHAN_PREMIUM);   // total tambahan Rp15000
    }

    // Biaya Express + Rp10.000 (memakai super agar kode Express dipakai ulang)
    @Override
    public int hitungBiaya(int berat) throws Exception {
        return super.hitungBiaya(berat) + TAMBAHAN_PREMIUM;
    }
}