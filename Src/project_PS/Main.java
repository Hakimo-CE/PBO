package project_PS;

import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.InputMismatchException;
import java.util.Scanner;

// [PERTEMUAN 1 - Intro OOP] class utama berisi main(), titik awal program dijalankan
public class Main {
    // [PERTEMUAN 2 - Tipe Data & Variabel] variabel static (dipakai bersama semua method)
    static Scanner input = new Scanner(System.in);

    // =====================================================================
    // [PERTEMUAN 11 - Exception Handling]
    // =====================================================================

    // [PERTEMUAN 11] Membaca bilangan bulat yang harus berada di antara min dan max.
    // - while (true)   : mengulang terus sampai input valid
    // - try            : kode yang berpotensi error (nextInt, dan throw kalau di luar rentang)
    // - catch spesifik : InputMismatchException (user mengetik huruf) -> ditaruh DULU
    // - catch umum     : Exception (pesan dari throw) -> ditaruh PALING AKHIR
    // - break          : keluar dari perulangan ketika input sudah valid
    static int bacaAngka(String pesan, int min, int max) {
        int hasil = 0;
        while (true) {
            try {
                System.out.print(pesan);
                hasil = input.nextInt();

                // [PERTEMUAN 11] Pelontaran Exception: melempar error sendiri kalau nilainya tidak valid
                if (hasil < min || hasil > max) {
                    throw new Exception("Angka harus antara " + min + " sampai " + max + "!");
                }
                break;   // valid -> keluar dari loop
            } catch (InputMismatchException e) {            // spesifik dulu
                System.out.println("Harus berupa angka bulat!");
                input.next();                                // buang input salah dari buffer
            } catch (Exception e) {                          // umum paling akhir
                System.out.println(e.getMessage());
            }
        }
        return hasil;
    }

    // [PERTEMUAN 11] Method dengan "throws": memberi tahu bahwa method ini bisa melempar Exception
    // Pemeriksaan stok & jam tutup. Exception ditangkap oleh pemanggilnya (di jalankan()).
    static void validasiSewa(Konsol konsol, int jamMulai, int durasi) throws Exception {
        if (konsol.getStok() <= 0) {
            throw new Exception("Stok " + konsol.getJenis() + " sudah habis!");
        }
        if (jamMulai + durasi > 22) {
            throw new Exception("Penyewaan melewati jam tutup! Rental hanya buka pukul 10.00-22.00.");
        }
    }

    // [PERTEMUAN 11] Multi-catch + finally: membagi tagihan untuk patungan
    static void bagiPatungan(long total) {
        while (true) {
            try {
                System.out.print("\nTagihan dibagi berapa orang? ");
                int orang = input.nextInt();
                if (orang < 0) {
                    System.out.println("Jumlah orang tidak boleh negatif!");
                    continue;
                }
                long perOrang = total / orang;   // orang = 0 -> ArithmeticException
                // kalau cuma 1 orang, tidak perlu menampilkan pembagian
                if (orang > 1) {
                    System.out.println("Per orang bayar: Rp" + perOrang);
                }
                break;
            } catch (InputMismatchException e) {
                System.out.println("Harus berupa angka bulat!");
                input.next();
            } catch (ArithmeticException e) {
                System.out.println("Pembagian dengan nol tidak diperbolehkan!");
            } finally {
                // finally SELALU dijalankan, baik berhasil maupun error
                System.out.println("--- Pengecekan patungan selesai ---");
            }
        }
    }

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
    // [PERTEMUAN 3 - Control Statement] if (uang cukup / kurang)
    // Uang harus PAS atau LEBIH. Kalau kurang, pembayaran DITOLAK dan diminta ulang (tidak boleh ngutang)
    static void bayar(long tagihan) {
        while (true) {
            // [PERTEMUAN 11] input uang dibaca lewat bacaAngka() supaya aman dari salah ketik
            int bayar = bacaAngka("\nUang bayar: ", 0, Integer.MAX_VALUE);

            if (bayar >= tagihan) {
                System.out.println("LUNAS, kembalian Rp" + (bayar - tagihan));
                break;   // uang cukup -> pembayaran selesai
            }
            System.out.println("DITOLAK! Uang kurang Rp" + (tagihan - bayar)
                    + ". Gak boleh ngutang, bayar pas atau lebih!");
        }
    }

    // [PERTEMUAN 4 - Function & Parameter] function yang mengembalikan array
    // Pesan makanan & minuman. Mengembalikan jumlah pesanan tiap menu (index sama dengan Menu.DAFTAR)
    static int[] pesanMenu() {
        int[] jumlah = new int[Menu.DAFTAR.length];

        if (bacaAngka("\nMau pesan makanan/minuman? (1 = Ya, 0 = Tidak): ", 0, 1) != 1) {
            return jumlah;
        }

        while (true) {
            Menu.tampilkan();
            // [PERTEMUAN 11] pilihan menu otomatis divalidasi (0 sampai jumlah menu)
            int pilih = bacaAngka("Pilih menu: ", 0, Menu.DAFTAR.length);

            // [PERTEMUAN 3 - Control Statement] if
            if (pilih == 0) {
                break;
            }

            int qty = bacaAngka("Jumlah " + Menu.DAFTAR[pilih - 1].getNama() + ": ", 1, 100);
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
        int pilih = bacaAngka("Pilih: ", 1, 4);

        // [PERTEMUAN 3 - Control Statement] if untuk memilih kondisi
        if (pilih == 1) {
            System.out.println("Konsol dikembalikan dalam kondisi baik. Tidak ada kompensasi.");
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

        System.out.println("Tingkat kerusakan:");
        System.out.println("1. Ringan (biaya perbaikan 30%)");
        System.out.println("2. Berat / tidak bisa dipakai (ganti baru 100%)");
        int tingkat = bacaAngka("Pilih: ", 1, 2);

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

    // [PERTEMUAN 11 - Exception Handling] try - catch - finally di level paling luar:
    // kalau ada error tak terduga di mana pun, program tidak crash tapi menampilkan pesan,
    // dan finally memastikan Scanner SELALU ditutup.
    public static void main(String[] args) {
        try {
            jalankan();
        } catch (Exception e) {
            System.out.println("\nTerjadi kesalahan: " + e.getMessage());
        } finally {
            input.close();
            System.out.println("\n=== Terima kasih sudah menyewa ===");
        }
    }

    static void jalankan() {
        // [PERTEMUAN 2 - Tipe Data & Variabel] variabel bertipe objek (DateTimeFormatter)
        DateTimeFormatter format = DateTimeFormatter.ofPattern("HH.mm");

        System.out.println("=== RENTAL PLAYSTATION ===");
        System.out.println("Jam buka   : 10.00");
        System.out.println("Jam tutup  : 22.00");
        System.out.println("--------------------------");

        // [PERTEMUAN 2] tipe data int; [PERTEMUAN 11] dibaca lewat bacaAngka() yang aman dari salah ketik
        int stokps4 = bacaAngka("Stok PS4: ", 0, 100);
        int stokps5 = bacaAngka("Stok PS5: ", 0, 100);
        input.nextLine();

        // [PERTEMUAN 1 - Intro OOP] membuat OBJEK dengan "new"
        // [PERTEMUAN 10 - Polymorphism] UPCASTING: objek PS4/PS5 disimpan di variabel bertipe SUPERCLASS (Konsol)
        Konsol ps4 = new PS4(stokps4);
        Konsol ps5 = new PS5(stokps5);

        System.out.print("Nama pelanggan: ");
        String nama = input.nextLine();     // [PERTEMUAN 2] tipe data String

        System.out.print("No. HP: ");
        String noHp = input.nextLine();

        int tipe = bacaAngka("Tipe pelanggan (1 = Reguler, 2 = Member): ", 1, 2);

        // [PERTEMUAN 3 - Control Statement] switch expression untuk memilih jenis objek
        // [PERTEMUAN 10 - Polymorphism] UPCASTING: PelangganMember disimpan di variabel bertipe Pelanggan
        Pelanggan pelanggan = switch (tipe) {
            case 1 -> new Pelanggan(nama, noHp);
            default -> new PelangganMember(nama, noHp);
        };

        // [PERTEMUAN 8-9 - Inheritance] getInfo() dipakai dari superclass Konsol oleh PS4 dan PS5
        System.out.println("\n1. " + ps4.getInfo());
        System.out.println("2. " + ps5.getInfo());

        int pilihan = bacaAngka("Pilih konsol: ", 1, 2);

        // [PERTEMUAN 3 - Control Statement] if - else
        Konsol konsol = (pilihan == 1) ? ps4 : ps5;

        int jamMulai = bacaAngka("Jam mulai bermain (10-21): ", 10, 21);
        int durasi = bacaAngka("Durasi bermain (jam): ", 1, 12);

        // [PERTEMUAN 11 - Exception Handling] memanggil method yang memakai "throws":
        // wajib dibungkus try-catch. Kalau gagal, tampilkan pesan error lalu hentikan penyewaan.
        try {
            validasiSewa(konsol, jamMulai, durasi);
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
            return;
        } finally {
            // [PERTEMUAN 11] finally SELALU dijalankan: berhasil, error, bahkan saat "return" di atas
            System.out.println("--- Validasi penyewaan selesai ---");
        }

        LocalTime mulai = LocalTime.of(jamMulai, 0);
        LocalTime selesai = mulai.plusHours(durasi);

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

        // [PERTEMUAN 11 - Exception Handling] patungan: multi-catch + finally
        bagiPatungan(total);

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
    }
}