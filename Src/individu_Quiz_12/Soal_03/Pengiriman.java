package Soal_03;
// Superclass semua layanan pengiriman
public class Pengiriman {
    protected String namaLayanan;
    protected int tarifPerKg;
    protected int biayaTambahan;   // ditampilkan di struk

    public Pengiriman(String namaLayanan, int tarifPerKg, int biayaTambahan) {
        this.namaLayanan = namaLayanan;
        this.tarifPerKg = tarifPerKg;
        this.biayaTambahan = biayaTambahan;
    }

    public String getNamaLayanan() {
        return namaLayanan;
    }

    public int getTarifPerKg() {
        return tarifPerKg;
    }

    public int getBiayaTambahan() {
        return biayaTambahan;
    }

    // Validasi berat (1-50 kg) + biaya dasar = berat x tarif.
    // throws Exception: method ini bisa melempar exception ke pemanggilnya.
    public int hitungBiaya(int berat) throws Exception {
        if (berat < 1) {
            throw new Exception("Berat barang tidak boleh kurang dari 1 kg.");
        }
        if (berat > 50) {
            throw new Exception("Berat barang tidak boleh lebih dari 50 kg.");
        }
        return berat * tarifPerKg;
    }
}