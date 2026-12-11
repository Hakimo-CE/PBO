package project_PS;

// Daftar makanan & minuman yang dijual di rental
public class Menu {
    private final String nama;
    private final String kategori;
    private final int harga;

    public Menu(String nama, String kategori, int harga) {
        this.nama = nama;
        this.kategori = kategori;
        this.harga = harga;
    }

    public String getNama() {
        return nama;
    }

    public String getKategori() {
        return kategori;
    }

    public int getHarga() {
        return harga;
    }

    // Daftar menu (mau tambah menu baru? tinggal tambah satu baris di sini)
    public static final Menu[] DAFTAR = {
        new Menu("Indomie Goreng", "Makanan", 8000),
        new Menu("Nasi Goreng", "Makanan", 15000),
        new Menu("Kentang Goreng", "Makanan", 12000),
        new Menu("Roti Bakar", "Makanan", 10000),
        new Menu("Es Teh", "Minuman", 5000),
        new Menu("Kopi Susu", "Minuman", 10000),
        new Menu("Air Mineral", "Minuman", 4000),
        new Menu("Minuman Soda", "Minuman", 8000)
    };

    public static void tampilkan() {
        System.out.println("\n=== MENU MAKANAN & MINUMAN ===");
        for (int i = 0; i < DAFTAR.length; i++) {
            System.out.println((i + 1) + ". " + DAFTAR[i].nama + " (" + DAFTAR[i].kategori + ") - Rp" + DAFTAR[i].harga);
        }
        System.out.println("0. Selesai pesan");
    }
}