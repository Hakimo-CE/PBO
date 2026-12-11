package project_PS;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

public class Main {
    static Scanner input = new Scanner(System.in);

    static int hitungDiskon(int durasi) {
        if (durasi > 5) {
            return 10;
        } else if (durasi >= 3) {
            return 5;
        }
        return 0;
    }

    // Total = (sewa setelah diskon durasi & diskon member + makanan/minuman) + PPN 10%
    static long hitungTotal(int harga, int durasi, int diskonMember, int totalMenu) {
        int subtotal = harga * durasi;
        int setelahDiskon = subtotal - subtotal * hitungDiskon(durasi) / 100;
        int sewaBersih = setelahDiskon - setelahDiskon * diskonMember / 100;
        int dasarPajak = sewaBersih + totalMenu;

        return dasarPajak + Math.round(dasarPajak * 0.10f);
    }

    static void bayar(long tagihan) {
        System.out.print("\nUang bayar: ");
        int bayar = input.nextInt();

        if (bayar >= tagihan) {
            System.out.println("LUNAS, kembalian Rp" + (bayar - tagihan));
        } else {
            System.out.println("BELUM LUNAS, kurang Rp" + (tagihan - bayar));
        }
    }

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

    // Cek kerusakan saat konsol dikembalikan. Mengembalikan biaya kompensasi (0 jika tidak ada kerusakan)
    static int cekKerusakan(Konsol konsol) {
        System.out.println("\n=== PENGEMBALIAN & CEK KERUSAKAN ===");
        System.out.println("1. Tidak ada kerusakan");
        System.out.println("2. Stik rusak");
        System.out.println("3. Konsol rusak");
        System.out.println("4. Kabel HDMI rusak");
        System.out.print("Pilih: ");
        int pilih = input.nextInt();

        if (pilih == 1) {
            System.out.println("Konsol dikembalikan dalam kondisi baik. Tidak ada kompensasi.");
            return 0;
        }
        if (pilih < 2 || pilih > 4) {
            System.out.println("Pilihan tidak valid, dianggap tidak ada kerusakan.");
            return 0;
        }

        String barang = switch (pilih) {
            case 2 -> "Stik " + konsol.getJenis();
            case 3 -> "Konsol " + konsol.getJenis();
            default -> "Kabel HDMI";
        };
        // Harga barang berbeda tiap konsol (PS4 / PS5) -> polymorphism lewat method yang di-override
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

    public static void main(String[] args) {
        DateTimeFormatter format = DateTimeFormatter.ofPattern("HH.mm");

        System.out.println("=== RENTAL PLAYSTATION ===");
        System.out.println("Jam buka   : 10.00");
        System.out.println("Jam tutup  : 22.00");
        System.out.println("--------------------------");

        System.out.print("Stok PS4: ");
        int stokps4 = input.nextInt();

        System.out.print("Stok PS5: ");
        int stokps5 = input.nextInt();
        input.nextLine();

        // Inheritance: objek dibuat dari SUBCLASS (PS4/PS5), disimpan di variabel bertipe SUPERCLASS (Konsol)
        Konsol ps4 = new PS4(stokps4);
        Konsol ps5 = new PS5(stokps5);

        System.out.print("Nama pelanggan: ");
        String nama = input.nextLine();

        System.out.print("No. HP: ");
        String noHp = input.nextLine();

        System.out.print("Tipe pelanggan (1 = Reguler, 2 = Member): ");
        int tipe = input.nextInt();

        // Upcasting: PelangganMember disimpan di variabel bertipe Pelanggan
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

        // getInfo() dipakai dari superclass Konsol oleh PS4 dan PS5
        System.out.println("\n1. " + ps4.getInfo());
        System.out.println("2. " + ps5.getInfo());

        System.out.print("Pilih konsol: ");
        int pilihan = input.nextInt();

        Konsol konsol;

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

        // Pesan makanan & minuman (Menu.java)
        int[] pesanan = pesanMenu();
        int totalMenu = 0;
        for (int i = 0; i < pesanan.length; i++) {
            totalMenu += pesanan[i] * Menu.DAFTAR[i].getHarga();
        }

        int subtotal = konsol.getHargaSewa() * durasi;
        int diskon = hitungDiskon(durasi);
        int jumlahDiskon = subtotal * diskon / 100;
        int setelahDiskon = subtotal - jumlahDiskon;
        int diskonMember = pelanggan.getDiskonMember();
        int jumlahDiskonMember = setelahDiskon * diskonMember / 100;
        int dasarPajak = setelahDiskon - jumlahDiskonMember + totalMenu;
        long ppn = Math.round(dasarPajak * 0.10);
        long total = hitungTotal(konsol.getHargaSewa(), durasi, diskonMember, totalMenu);

        konsol.kurangiStok();

        System.out.println("\n=== STRUK PENYEWAAN ===");
        System.out.println("Nama        : " + pelanggan.getNama());
        System.out.println("No. HP      : " + pelanggan.getNoHp());
        System.out.println("Tipe        : " + pelanggan.getTipe());   // hasil override di PelangganMember
        System.out.println("Konsol      : " + konsol.getJenis());
        System.out.println("Fasilitas   : " + konsol.getFasilitas()); // method hasil override di PS4/PS5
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

        input.close();
    }
}