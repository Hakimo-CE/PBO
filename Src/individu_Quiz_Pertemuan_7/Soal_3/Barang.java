package Soal_3;
public class Barang {
    // Encapsulation: semua atribut private, hanya bisa diakses lewat method
    private String kodeBarang;
    private String namaBarang;
    private int harga;
    private int stok;

    // Aturan diskon: 10% jika subtotal minimal Rp500.000
    private static final int BATAS_DISKON = 500000;
    private static final int PERSEN_DISKON = 10;

    // Constructor: menolak harga <= 0 dan stok awal negatif
    public Barang(String kodeBarang, String namaBarang, int harga, int stok) {
        if (harga <= 0) {
            throw new IllegalArgumentException("Harga harus lebih dari 0.");
        }
        if (stok < 0) {
            throw new IllegalArgumentException("Stok awal tidak boleh negatif.");
        }
        this.kodeBarang = kodeBarang;
        this.namaBarang = namaBarang;
        this.harga = harga;
        this.stok = stok;
    }

    // Getter: untuk membaca data barang
    public String getKodeBarang() {
        return kodeBarang;
    }

    public String getNamaBarang() {
        return namaBarang;
    }

    public int getHarga() {
        return harga;
    }

    public int getStok() {
        return stok;
    }

    // Menambah stok; ditolak jika jumlah <= 0. Mengembalikan true jika berhasil
    public boolean tambahStok(int jumlah) {
        if (jumlah <= 0) {
            return false;
        }
        stok += jumlah;
        return true;
    }

    // Mengurangi stok karena penjualan; ditolak jika jumlah <= 0 atau melebihi stok
    public boolean jualBarang(int jumlah) {
        if (jumlah <= 0 || jumlah > stok) {
            return false;
        }
        stok -= jumlah;
        return true;
    }

    // Subtotal = harga x jumlah
    public int hitungSubtotal(int jumlah) {
        return harga * jumlah;
    }

    // Diskon 10% hanya jika subtotal >= Rp500.000
    public int hitungDiskon(int jumlah) {
        int subtotal = hitungSubtotal(jumlah);
        if (subtotal >= BATAS_DISKON) {
            return subtotal * PERSEN_DISKON / 100;
        }
        return 0;
    }

    // Total bayar = subtotal - diskon
    public int hitungTotal(int jumlah) {
        return hitungSubtotal(jumlah) - hitungDiskon(jumlah);
    }
}