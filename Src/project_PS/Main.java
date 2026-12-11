package project_PS;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

// [PERTEMUAN 1 - Intro OOP] class utama berisi main(), titik awal program dijalankan
public class Main {
    // [PERTEMUAN 2 - Tipe Data & Variabel] variabel static (dipakai bersama semua method)
    static Scanner input = new Scanner(System.in);

    // [PERTEMUAN 11 - Exception Handling] BELUM DIIMPLEMENTASIKAN.
    // Nanti: setiap input.nextInt() dibungkus try-catch (InputMismatchException)
    // supaya program tidak crash kalau user mengetik huruf, lalu minta input ulang.

    // [PERTEMUAN 4 - Function & Parameter] function dengan 1 parameter (durasi) dan nilai balik int
    // [PERTEMUAN 3 - Control Statement] if - else if - return (3 kondisi)
    static int hitungDiskon(int durasi) {
        if (durasi > 5) {
            return 10;
        } else if (durasi >= 3) {
            return 5;
        }
        return 0;
    }

    // [PERTEMUAN 4 - Function & Parameter] function dengan 4 parameter dan nilai balik long
    // Total = (sewa setelah diskon durasi & diskon member + makanan/minuman) + PPN 10%
    // [PERTEMUAN 2 - Ekspresi & Operator] operator aritmatika (* / - +)
    static long hitungTotal(int harga, int durasi, int diskonMember, int totalMenu) {
        int subtotal = harga * durasi;
        int setelahDiskon = subtotal - subtotal * hitungDiskon(durasi) / 100;
        int sewaBersih = setelahDiskon - setelahDiskon * diskonMember / 100;
        int dasarPajak = sewaBersih + totalMenu;

        return dasarPajak + Math.round(dasarPajak * 0.10f);
    }

    // [PERTEMUAN 4 - Function & Parameter] function void dengan parameter
    // [PERTEMUAN 3 - Control Statement] if - else (2 kondisi)
    static void bayar(long tagihan) {
        System.out.print("\nUang bayar: ");
        int bayar = input.nextInt();

        if (bayar >= tagihan) {
            System.out.println("LUNAS, kembalian Rp" + (bayar - tagihan));
        } else {
            System.out.println("BELUM LUNAS, kurang Rp" + (tagihan - bayar));
        }
    }

    // [PERTEMUAN 4 - Function & Parameter] function yang mengembalikan array
    // Pesan makanan & minuman. Mengembalikan jumlah pesanan tiap menu (index sama dengan Menu.DAFTAR)
    static int[] pesanMenu() {
        int[] jumlah = new int[Menu.DAFTAR.length];

        System.out.print("\nMau pesan makanan/minuman? (1 = Ya, 0 = Tidak): ");
        if (input.nextInt() != 1) {
            return jumlah;
        }

        while (true) {
            Menu.tampilkan();
            System.out.print("Pilih menu: ");
            int pilih = input.nextInt();

            // [PERTEMUAN 3 - Control Statement] if untuk validasi pilihan
            if (pilih == 0) {
                break;
            }
            if (pilih < 1 || pilih > Menu.DAFTAR.length) {
                System.out.println("Menu tidak tersedia!");
                continue;
            }

            System.out.print("Jumlah " + Menu.DAFTAR[pilih - 1].getNama() + ": ");
            int qty = input.nextInt();
            if (qty <= 0) {
                System.out.println("Jumlah harus lebih dari 0!");
                continue;
            }
            jumlah[pilih - 1] += qty;
        }
        return jumlah;
    }

    // [PERTEMUAN 4 - Function & Parameter] function dengan parameter OBJEK (Konsol) dan nilai balik int
    // Cek kerusakan saat konsol dikembalikan. Mengembalikan biaya kompensasi (0 jika tidak ada kerusakan)
    static int cekKerusakan(Konsol konsol) {
        System.out.println("\n=== PENGEMBALIAN & CEK KERUSAKAN ===");
        System.out.println("1. Tidak ada kerusakan");
        System.out.println("2. Stik rusak");
        System.out.println("3. Konsol rusak");
        System.out.println("4. Kabel HDMI rusak");
        System.out.print("Pilih: ");
        int pilih = input.nextInt();

        // [PERTEMUAN 3 - Control Statement] if untuk memilih kondisi
        if (pilih == 1) {
            System.out.println("Konsol dikembalikan dalam kondisi baik. Tidak ada kompensasi.");
            return 0;
        }
        if (pilih < 2 || pilih > 4) {
            System.out.println("Pilihan tidak valid, dianggap tidak ada kerusakan.");
            return 0;
        }

        // [PERTEMUAN 3 - Control Statement] SWITCH (percabangan banyak kondisi)
        String barang = switch (pilih) {
            case 2 -> "Stik " + konsol.getJenis();
            case 3 -> "Konsol " + konsol.getJenis();
            default -> "Kabel HDMI";
        };
        // [PERTEMUAN 10 - Polymorphism] "konsol" bertipe Konsol, tapi yang dijalankan method milik PS4 atau PS5 (sesuai objek aslinya)
        int hargaBarang = switch (pilih) {
            case 2 -> konsol.getHargaGantiStik();
            case 3 -> konsol.getHargaGantiKonsol();
            default -> 75000;
        };

        int tingkat;
        do {
            System.out.println("Tingkat kerusakan:");
            System.out.println("1. Ringan (biaya perbaikan 30%)");
            System.out.println("2. Berat / tidak bisa dipakai (ganti baru 100%)");
            System.out.print("Pilih: ");
            tingkat = input.nextInt();
        } while (tingkat != 1 && tingkat != 2);

        int persen = (tingkat == 1) ? 30 : 100;
        int kompensasi = hargaBarang * persen / 100;

        System.out.println("\n=== STRUK KOMPENSASI ===");
        System.out.println("Barang rusak  : " + barang);
        System.out.println("Harga barang  : Rp" + hargaBarang);
        System.out.println("Tingkat       : " + (tingkat == 1 ? "Ringan" : "Berat") + " (" + persen + "%)");
        System.out.println("Kompensasi    : Rp" + kompensasi);
        return kompensasi;
    }

    // =====================================================================
    // [PERTEMUAN 7 - Memory Management]
    // =====================================================================

    // a. A typical calling sequence
    // Urutan: main() -> urutanPemanggilan() -> hitungTotal() -> hitungDiskon()
    // Setiap method yang dipanggil dibuatkan call frame lalu di-"push" ke call stack.
    // Saat method selesai (return), call frame-nya di-"pop" dan kontrol kembali ke pemanggil.
    static void urutanPemanggilan(int harga, int durasi) {
        System.out.println("a. Typical Calling Sequence");
        System.out.println("   main()                 -> memanggil urutanPemanggilan()   [PUSH]");

        System.out.println("   urutanPemanggilan()    -> memanggil hitungTotal()         [PUSH]");
        long total = hitungTotal(harga, durasi, 0, 0);

        System.out.println("   hitungTotal()          -> memanggil hitungDiskon()        [PUSH]");
        int diskon = hitungDiskon(durasi);
        System.out.println("   hitungDiskon()         -> return " + diskon + "%                    [POP]");

        System.out.println("   hitungTotal()          -> return Rp" + total + "              [POP]");
        System.out.println("   urutanPemanggilan()    -> selesai, kembali ke main()      [POP]");
    }

    // b. Call Frames - Simple Variables
    // Variabel bertipe primitif (int) disimpan LANGSUNG di dalam call frame (stack).
    // Parameter dikirim by value: yang diubah di sini hanya salinan, bukan variabel asli di main().
    static void variabelSederhana(int harga, int durasi) {
        int subtotal = harga * durasi;       // variabel lokal -> stack
        int diskon = hitungDiskon(durasi);   // variabel lokal -> stack

        System.out.println("b. Call Frames - Simple Variables");
        System.out.println("   Isi call frame variabelSederhana():");
        System.out.println("   - parameter harga    = " + harga);
        System.out.println("   - parameter durasi   = " + durasi);
        System.out.println("   - variabel subtotal  = " + subtotal);
        System.out.println("   - variabel diskon    = " + diskon);

        durasi = durasi + 100;               // hanya mengubah SALINAN durasi
        System.out.println("   durasi (salinan) diubah di dalam method menjadi " + durasi);
        // Saat method selesai, call frame di-pop -> semua variabel di atas hilang.
    }

    // c. Call Frames - Reference Variables
    // Variabel referensi (konsol, pelanggan, ...) disimpan di call frame (stack),
    // tetapi OBJEK-nya sendiri dibuat dengan "new" dan disimpan di heap.
    static void variabelReferensi(Konsol konsol, Pelanggan pelanggan) {
        Konsol alias = konsol;                           // referensi baru -> objek heap yang SAMA
        Konsol cadangan = new PS5(3);                    // objek BARU di heap

        System.out.println("c. Call Frames - Reference Variables");
        System.out.println("   Stack (call frame variabelReferensi)  ->  Heap (objek)");
        System.out.println("   konsol    --> Konsol  [" + konsol.getJenis() + ", stok " + konsol.getStok()
                + "]  id=" + System.identityHashCode(konsol));
        System.out.println("   alias     --> Konsol  [" + alias.getJenis() + ", stok " + alias.getStok()
                + "]  id=" + System.identityHashCode(alias));
        System.out.println("   cadangan  --> Konsol  [" + cadangan.getJenis() + ", stok " + cadangan.getStok()
                + "]  id=" + System.identityHashCode(cadangan));
        System.out.println("   pelanggan --> Pelanggan [" + pelanggan.getNama() + "]  id="
                + System.identityHashCode(pelanggan));
        System.out.println("   konsol == alias    : " + (konsol == alias) + "  (satu objek, dua referensi)");
        System.out.println("   konsol == cadangan : " + (konsol == cadangan) + " (dua objek berbeda)");
        // Saat method selesai, call frame di-pop -> referensi alias & cadangan hilang.
        // Objek "cadangan" di heap tidak punya referensi lagi -> dibersihkan Garbage Collector.
        // Objek "konsol" & "pelanggan" tetap hidup karena masih dipegang oleh main().
    }

    public static void main(String[] args) {
        // [PERTEMUAN 2 - Tipe Data & Variabel] variabel bertipe objek (DateTimeFormatter)
        DateTimeFormatter format = DateTimeFormatter.ofPattern("HH.mm");

        System.out.println("=== RENTAL PLAYSTATION ===");
        System.out.println("Jam buka   : 10.00");
        System.out.println("Jam tutup  : 22.00");
        System.out.println("--------------------------");

        System.out.print("Stok PS4: ");
        int stokps4 = input.nextInt();      // [PERTEMUAN 2] tipe data int

        System.out.print("Stok PS5: ");
        int stokps5 = input.nextInt();
        input.nextLine();

        // [PERTEMUAN 1 - Intro OOP] membuat OBJEK dengan "new"
        // [PERTEMUAN 10 - Polymorphism] UPCASTING: objek PS4/PS5 disimpan di variabel bertipe SUPERCLASS (Konsol)
        Konsol ps4 = new PS4(stokps4);
        Konsol ps5 = new PS5(stokps5);

        System.out.print("Nama pelanggan: ");
        String nama = input.nextLine();     // [PERTEMUAN 2] tipe data String

        System.out.print("No. HP: ");
        String noHp = input.nextLine();

        System.out.print("Tipe pelanggan (1 = Reguler, 2 = Member): ");
        int tipe = input.nextInt();

        // [PERTEMUAN 3 - Control Statement] switch expression untuk memilih jenis objek
        // [PERTEMUAN 10 - Polymorphism] UPCASTING: PelangganMember disimpan di variabel bertipe Pelanggan
        Pelanggan pelanggan = switch (tipe) {
            case 1 -> new Pelanggan(nama, noHp);
            case 2 -> new PelangganMember(nama, noHp);
            default -> null;
        };

        if (pelanggan == null) {
            System.out.println("Pilihan tipe pelanggan salah!");
            input.close();
            return;
        }

        // [PERTEMUAN 8-9 - Inheritance] getInfo() dipakai dari superclass Konsol oleh PS4 dan PS5
        System.out.println("\n1. " + ps4.getInfo());
        System.out.println("2. " + ps5.getInfo());

        System.out.print("Pilih konsol: ");
        int pilihan = input.nextInt();

        Konsol konsol;

        // [PERTEMUAN 3 - Control Statement] SWITCH
        switch (pilihan) {
            case 1 -> konsol = ps4;
            case 2 -> konsol = ps5;
            default -> {
                System.out.println("Pilihan salah!");
                input.close();
                return;
            }
        }

        System.out.print("Jam mulai bermain (10-21): ");
        int jamMulai = input.nextInt();

        System.out.print("Durasi bermain (jam): ");
        int durasi = input.nextInt();

        // [PERTEMUAN 3 - Control Statement] if dengan operator logika || (atau)
        if (durasi <= 0 || jamMulai < 10 || jamMulai >= 22 || konsol.getStok() <= 0) {
            System.out.println("Input tidak valid atau stok habis!");
            input.close();
            return;
        }

        LocalTime mulai = LocalTime.of(jamMulai, 0);
        LocalTime selesai = mulai.plusHours(durasi);

        if (jamMulai + durasi > 22) {
            System.out.println("Penyewaan melewati jam tutup!");
            System.out.println("Rental hanya buka pukul 10.00-22.00.");
            input.close();
            return;
        }

        // [PERTEMUAN 4 - Function & Parameter] memanggil function pesanMenu() (nilai baliknya array)
        int[] pesanan = pesanMenu();
        int totalMenu = 0;
        for (int i = 0; i < pesanan.length; i++) {
            totalMenu += pesanan[i] * Menu.DAFTAR[i].getHarga();
        }

        // [PERTEMUAN 2 - Ekspresi & Operator] perhitungan harga dengan operator * / - +
        // [PERTEMUAN 5-6 - Encapsulation] data diambil lewat getter, bukan akses langsung
        int subtotal = konsol.getHargaSewa() * durasi;
        int diskon = hitungDiskon(durasi);                // [PERTEMUAN 4] memanggil function
        int jumlahDiskon = subtotal * diskon / 100;
        int setelahDiskon = subtotal - jumlahDiskon;
        int diskonMember = pelanggan.getDiskonMember();   // [PERTEMUAN 10 - Polymorphism] Reguler = 0%, Member = 10%
        int jumlahDiskonMember = setelahDiskon * diskonMember / 100;
        int dasarPajak = setelahDiskon - jumlahDiskonMember + totalMenu;
        long ppn = Math.round(dasarPajak * 0.10);
        long total = hitungTotal(konsol.getHargaSewa(), durasi, diskonMember, totalMenu);

        konsol.kurangiStok();

        System.out.println("\n=== STRUK PENYEWAAN ===");
        System.out.println("Nama        : " + pelanggan.getNama());
        System.out.println("No. HP      : " + pelanggan.getNoHp());
        System.out.println("Tipe        : " + pelanggan.getTipe());   // [PERTEMUAN 10 - Polymorphism] Reguler / Member tergantung objeknya
        System.out.println("Konsol      : " + konsol.getJenis());
        System.out.println("Fasilitas   : " + konsol.getFasilitas()); // [PERTEMUAN 10 - Polymorphism] isi beda untuk PS4 dan PS5
        System.out.println("Durasi      : " + durasi + " jam");
        System.out.println("Mulai       : " + mulai.format(format));
        System.out.println("Waktu habis : " + selesai.format(format));
        System.out.println("Subtotal    : Rp" + subtotal);
        System.out.println("Diskon (" + diskon + "%): Rp" + jumlahDiskon);
        System.out.println("Diskon Member (" + diskonMember + "%): Rp" + jumlahDiskonMember);

        if (totalMenu > 0) {
            System.out.println("Pesanan     :");
            for (int i = 0; i < pesanan.length; i++) {
                if (pesanan[i] > 0) {
                    System.out.println("  - " + Menu.DAFTAR[i].getNama() + " x" + pesanan[i]
                            + " = Rp" + (pesanan[i] * Menu.DAFTAR[i].getHarga()));
                }
            }
            System.out.println("Total Menu  : Rp" + totalMenu);
        }

        System.out.println("PPN (10%)   : Rp" + ppn);
        System.out.println("Total       : Rp" + total);

        bayar(total);

        System.out.println("Sisa stok   : " + konsol.getStok());

        System.out.println("\n=== INFORMASI PEMILIK ===");
        System.out.println("Pelanggan harus selesai bermain pukul " + selesai.format(format));

        if (selesai.equals(LocalTime.of(22, 0))) {
            System.out.println("Waktu bermain berakhir tepat saat rental tutup.");
        }

        // Saat konsol dikembalikan: cek kerusakan & hitung kompensasi
        int kompensasi = cekKerusakan(konsol);
        if (kompensasi > 0) {
            bayar(kompensasi);
        }

        // ===== [PERTEMUAN 7 - Memory Management] =====
        System.out.println("\n=== DEMO MEMORY MANAGEMENT ===");
        urutanPemanggilan(konsol.getHargaSewa(), durasi);       // a. typical calling sequence
        System.out.println();
        variabelSederhana(konsol.getHargaSewa(), durasi);       // b. call frames - simple variables
        System.out.println("   durasi di main() tetap     = " + durasi + " (tidak ikut berubah)");
        System.out.println();
        variabelReferensi(konsol, pelanggan);                   // c. call frames - reference variables

        input.close();
    }
}