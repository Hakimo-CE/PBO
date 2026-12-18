package Soal_02;
import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        try (Scanner input = new Scanner(System.in)) {
        boolean berhasil = false;

        // Perulangan: ulangi input sampai satu transaksi berhasil
        while (!berhasil) {
            System.out.println("1. Motor");
            System.out.println("2. Mobil");
            System.out.println("3. Bus");

            try {
                System.out.print("Pilih jenis kendaraan : ");
                int pilihan = input.nextInt();

                // Referensi bertipe Kendaraan (superclass) -> polymorphism
                Kendaraan kendaraan;
                switch (pilihan) {
                    case 1 -> kendaraan = new Motor();
                    case 2 -> kendaraan = new Mobil();
                    case 3 -> kendaraan = new Bus();
                    default -> throw new IllegalArgumentException("Pilihan kendaraan tidak tersedia.");
                }

                System.out.print("Masukkan lama parkir : ");
                int jam = input.nextInt();

                if (jam <= 0) {
                    throw new IllegalArgumentException("Lama parkir harus lebih dari 0.");
                }

                // hitungBiaya() yang dipanggil mengikuti objek asli (Motor/Mobil/Bus)
                int total = kendaraan.hitungBiaya(jam);

                System.out.println("===== STRUK PARKIR =====");
                System.out.println("Jenis kendaraan : " + kendaraan.getJenisKendaraan());
                System.out.println("Tarif per jam : Rp" + kendaraan.getTarifPerJam());
                System.out.println("Lama parkir : " + jam + " jam");
                System.out.println("Total biaya : Rp" + total);
                berhasil = true;

            } catch (InputMismatchException e) {
                System.out.println("Input harus berupa angka.");
                input.nextLine();   // buang input salah supaya tidak looping terus
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            } finally {
                // Selalu dijalankan pada setiap percobaan
                System.out.println("Proses pengecekan parkir selesai.");
            }

            if (!berhasil) {
                System.out.println("Silakan masukkan kembali data.");
                System.out.println();
                }
            }
        }
    }
}
