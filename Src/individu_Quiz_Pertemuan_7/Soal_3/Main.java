package Soal_3;
import java.util.Locale;
import java.util.Scanner;

public class Main {

    // Mengubah angka menjadi format rupiah, contoh: 150000 -> Rp150.000
    private static String rupiah(int angka) {
        return "Rp" + String.format(Locale.US, "%,d", angka).replace(',', '.');
    }

    // Membaca bilangan bulat; mengembalikan null jika input bukan angka
    private static Integer bacaAngka(Scanner input, String pesan) {
        System.out.print(pesan);
        String teks = input.nextLine().trim();
        try {
            return Integer.parseInt(teks);
        } catch (NumberFormatException e) {
            return null;
        }
    }

    private static void tampilkanBarang(Barang[] daftar) {
        System.out.println("=== DAFTAR BARANG ===");
        for (int i = 0; i < daftar.length; i++) {
            System.out.println((i + 1) + ". " + daftar[i].getKodeBarang()
                    + " | " + daftar[i].getNamaBarang()
                    + " | " + rupiah(daftar[i].getHarga())
                    + " | Stok: " + daftar[i].getStok());
        }
    }

    // Memilih barang berdasarkan nomor urut; null jika tidak valid
    private static Barang pilihBarang(Scanner input, Barang[] daftar) {
        tampilkanBarang(daftar);
        Integer nomor = bacaAngka(input, "Pilih nomor barang : ");
        if (nomor == null) {
            System.out.println("Input harus berupa angka.");
            return null;
        }
        if (nomor < 1 || nomor > daftar.length) {
            System.out.println("Nomor barang tidak tersedia.");
            return null;
        }
        return daftar[nomor - 1];
    }

    private static void tambahStok(Scanner input, Barang[] daftar) {
        Barang barang = pilihBarang(input, daftar);
        if (barang == null) {
            return;
        }
        Integer jumlah = bacaAngka(input, "Jumlah stok yang ditambah : ");
        if (jumlah == null) {
            System.out.println("Input harus berupa angka.");
        } else if (barang.tambahStok(jumlah)) {
            System.out.println("Stok berhasil ditambah. Stok " + barang.getNamaBarang()
                    + " sekarang : " + barang.getStok());
        } else {
            System.out.println("Jumlah tambah stok tidak valid (harus lebih dari 0 dan tidak melebihi batas).");
        }
    }

    private static void beliBarang(Scanner input, Barang[] daftar) {
        Barang barang = pilihBarang(input, daftar);
        if (barang == null) {
            return;
        }
        Integer jumlah = bacaAngka(input, "Jumlah beli : ");
        if (jumlah == null) {
            System.out.println("Input harus berupa angka.");
            return;
        }
        if (jumlah <= 0) {
            System.out.println("Transaksi gagal! Jumlah beli harus lebih dari 0.");
            return;
        }
        if (jumlah > barang.getStok()) {
            System.out.println("Transaksi gagal! Stok tidak mencukupi (stok tersedia : "
                    + barang.getStok() + ").");
            return;
        }

        // Hitung dulu sebelum stok dikurangi
        int subtotal = barang.hitungSubtotal(jumlah);
        int diskon = barang.hitungDiskon(jumlah);
        int total = barang.hitungTotal(jumlah);

        // Stok hanya berubah lewat jualBarang()
        if (barang.jualBarang(jumlah)) {
            System.out.println("=== STRUK PEMBELIAN ===");
            System.out.println("Nama Barang : " + barang.getNamaBarang());
            System.out.println("Harga       : " + rupiah(barang.getHarga()));
            System.out.println("Jumlah      : " + jumlah);
            System.out.println("Subtotal    : " + rupiah(subtotal));
            System.out.println("Diskon 10%  : " + rupiah(diskon));
            System.out.println("Total Bayar : " + rupiah(total));
            System.out.println("Sisa Stok   : " + barang.getStok());
            System.out.println("Transaksi berhasil!");
        } else {
            System.out.println("Transaksi gagal!");
        }
    }

    public static void main(String[] args) {
        try (Scanner input = new Scanner(System.in)) {

        // Data awal barang (semua lolos validasi constructor)
        Barang[] daftar = {
            new Barang("B001", "Keyboard", 150000, 10),
            new Barang("B002", "Mouse", 75000, 20),
            new Barang("B003", "Monitor", 1200000, 5)
        };

        Integer pilihan = 0;
        // Program berulang sampai pengguna memilih 4 (keluar)
        while (pilihan == null || pilihan != 4) {
            System.out.println("=== MENU TOKO ===");
            System.out.println("1. Tampilkan Barang");
            System.out.println("2. Tambah Stok");
            System.out.println("3. Beli Barang");
            System.out.println("4. Keluar");
            pilihan = bacaAngka(input, "Pilih menu : ");


            if (pilihan == null) {
                System.out.println("Input harus berupa angka.");
            } else if (pilihan == 1) {
                tampilkanBarang(daftar);
            } else if (pilihan == 2) {
                tambahStok(input, daftar);
            } else if (pilihan == 3) {
                beliBarang(input, daftar);
            } else if (pilihan == 4) {
                System.out.println("Terima kasih. Program selesai.");
            } else {
                System.out.println("Menu tidak tersedia.");
            }
            System.out.println();
            }
        }
    }
}