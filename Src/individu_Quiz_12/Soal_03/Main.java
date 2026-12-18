package Soal_03;
import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
       try ( Scanner input = new Scanner(System.in)) {

        // Array objek bertipe Pengiriman (polymorphism)
        Pengiriman[] layanan = { new Reguler(), new Express(), new ExpressPremium() };

        int jumlahTransaksi = 0;
        int totalPendapatan = 0;
        boolean keluar = false;

        // Ulangi menu sampai pengguna memilih 0
        while (!keluar) {
            System.out.println("1. Reguler  2. Express");
            System.out.println("3. Express Premium  0. Keluar");
            String tahap = "pilihan";   // untuk membedakan pesan InputMismatchException

            try {
                System.out.print("Pilih layanan : ");
                int pilihan = input.nextInt();
                input.nextLine();   // buang sisa baris

                if (pilihan == 0) {
                    keluar = true;
                    continue;       // finally tetap jalan, tapi pesannya dibuat tidak tampil saat keluar
                }

                // Bisa melempar ArrayIndexOutOfBoundsException jika indeks tidak ada
                Pengiriman pengiriman = layanan[pilihan - 1];

                System.out.print("Nama pelanggan : ");
                String nama = input.nextLine();

                tahap = "berat";
                System.out.print("Berat barang : ");
                int berat = input.nextInt();
                input.nextLine();

                // Method di-throws Exception: berat tidak valid akan dilempar ke sini
                int total = pengiriman.hitungBiaya(berat);

                System.out.println();
                System.out.println("===== STRUK PENGIRIMAN =====");
                System.out.println("Nama pelanggan : " + nama);
                System.out.println("Jenis layanan : " + pengiriman.getNamaLayanan());
                System.out.println("Berat barang : " + berat + " kg");
                System.out.println("Tarif per kg : Rp" + pengiriman.getTarifPerKg());
                System.out.println("Biaya tambahan : Rp" + pengiriman.getBiayaTambahan());
                System.out.println("Total biaya : Rp" + total);
                System.out.println("Transaksi berhasil.");

                // Hanya transaksi berhasil yang masuk rekap
                jumlahTransaksi++;
                totalPendapatan += total;

            } catch (InputMismatchException e) {
                if (tahap.equals("pilihan")) {
                    System.out.println("Pilihan layanan harus berupa bilangan bulat.");
                } else {
                    System.out.println("Berat barang harus berupa bilangan bulat.");
                }
                System.out.println("Transaksi gagal.");
                input.nextLine();   // buang input salah
            } catch (ArrayIndexOutOfBoundsException e) {
                System.out.println("Pilihan layanan tidak tersedia.");
                System.out.println("Transaksi gagal.");
            } catch (Exception e) {
                System.out.println(e.getMessage());
                System.out.println("Transaksi gagal.");
            } finally {
                if (!keluar) {
                    System.out.println("Proses transaksi selesai.");
                    System.out.println();
                }
            }
        }

        System.out.println("Jumlah transaksi berhasil : " + jumlahTransaksi);
        System.out.println("Total pendapatan : Rp" + totalPendapatan);
        System.out.println("Terima kasih. Program selesai.");
        }
    }
}