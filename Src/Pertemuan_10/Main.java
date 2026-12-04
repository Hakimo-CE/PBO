
package Pertemuan_10;

import java.util.Scanner;

public class Main {

    // Katalog hewan: nama, makanan, ras, cara bergerak
    static final String[][] KATALOG = {
        // Berjalan
        {"sapi", "Herbivora", "Mamalia", "berjalan"},
        {"kambing", "Herbivora", "Mamalia", "berjalan"},
        {"domba", "Herbivora", "Mamalia", "berjalan"},
        {"kuda", "Herbivora", "Mamalia", "berjalan"},
        {"gajah", "Herbivora", "Mamalia", "berjalan"},
        {"jerapah", "Herbivora", "Mamalia", "berjalan"},
        {"zebra", "Herbivora", "Mamalia", "berjalan"},
        {"kelinci", "Herbivora", "Mamalia", "berjalan"},
        {"kerbau", "Herbivora", "Mamalia", "berjalan"},
        {"unta", "Herbivora", "Mamalia", "berjalan"},
        {"rusa", "Herbivora", "Mamalia", "berjalan"},
        {"badak", "Herbivora", "Mamalia", "berjalan"},
        {"panda", "folivora", "Mamalia", "berjalan"},
        {"koala", "Herbivora", "Mamalia", "berjalan"},
        {"kucing", "Karnivora", "Mamalia", "berjalan"},
        {"harimau", "Karnivora", "Mamalia", "berjalan"},
        {"singa", "Karnivora", "Mamalia", "berjalan"},
        {"macan tutul", "Karnivora", "Mamalia", "berjalan"},
        {"serigala", "Karnivora", "Mamalia", "berjalan"},
        {"cheetah", "Karnivora", "Mamalia", "berjalan"},
        {"komodo", "Karnivora", "Reptil", "berjalan"},
        {"laba-laba", "Karnivora", "Arakhnida", "berjalan"},
        {"kalajengking", "Karnivora", "Arakhnida", "berjalan"},
        {"anjing", "Omnivora", "Mamalia", "berjalan"},
        {"beruang", "Omnivora", "Mamalia", "berjalan"},
        {"babi", "Omnivora", "Mamalia", "berjalan"},
        {"monyet", "Omnivora", "Mamalia", "berjalan"},
        {"rakun", "Omnivora", "Mamalia", "berjalan"},
        {"tikus", "Omnivora", "Mamalia", "berjalan"},
        {"ayam", "Omnivora", "Aves", "berjalan"},
        {"kalkun", "Omnivora", "Aves", "berjalan"},
        {"burung unta", "Omnivora", "Aves", "berjalan"},
        {"semut", "Omnivora", "Serangga", "berjalan"},

        // Terbang
        {"elang", "Karnivora", "Aves", "terbang"},
        {"rajawali", "Karnivora", "Aves", "terbang"},
        {"albatros", "Karnivora", "Aves", "terbang"},
        {"burung hantu", "Karnivora", "Aves", "terbang"},
        {"capung", "Karnivora", "Serangga", "terbang"},
        {"merpati", "Herbivora", "Aves", "terbang"},
        {"kakatua", "Herbivora", "Aves", "terbang"},
        {"kupu-kupu", "Herbivora", "Serangga", "terbang"},
        {"lebah", "Herbivora", "Serangga", "terbang"},
        {"gagak", "Omnivora", "Aves", "terbang"},
        {"pipit", "Omnivora", "Aves", "terbang"},
        {"beo", "Omnivora", "Aves", "terbang"},
        {"camar", "Omnivora", "Aves", "terbang"},
        {"kolibri", "Omnivora", "Aves", "terbang"},

        // Berenang
        {"hiu", "Karnivora", "Ikan", "berenang"},
        {"pari", "Karnivora", "Ikan", "berenang"},
        {"tuna", "Karnivora", "Ikan", "berenang"},
        {"salmon", "Karnivora", "Ikan", "berenang"},
        {"kuda laut", "Karnivora", "Ikan", "berenang"},
        {"ikan cupang", "Karnivora", "Ikan", "berenang"},
        {"lumba-lumba", "Karnivora", "Mamalia", "berenang"},
        {"orca", "Karnivora", "Mamalia", "berenang"},
        {"paus biru", "Karnivora", "Mamalia", "berenang"},
        {"anjing laut", "Karnivora", "Mamalia", "berenang"},
        {"singa laut", "Karnivora", "Mamalia", "berenang"},
        {"pinguin", "Karnivora", "Aves", "berenang"},
        {"cumi-cumi", "Karnivora", "Moluska", "berenang"},
        {"ikan mas", "Omnivora", "Ikan", "berenang"},
        {"ikan lele", "Omnivora", "Ikan", "berenang"},
        {"ikan koi", "Omnivora", "Ikan", "berenang"},
        {"ikan nila", "Omnivora", "Ikan", "berenang"},
        {"gurami", "Omnivora", "Ikan", "berenang"},
        {"ikan badut", "Omnivora", "Ikan", "berenang"},
        {"dugong", "Herbivora", "Mamalia", "berenang"}
    };

    // Mencari hewan berdasarkan nama
    static String[] cariHewan(String nama) {
        for (String[] data : KATALOG) {
            if (data[0].equalsIgnoreCase(nama.trim())) {
                return data;
            }
        }
        return null;
    }

    public static void main(String[] args) {

        try (Scanner input = new Scanner(System.in)) {

        System.out.println("=== INPUT DATA HEWAN ===");
        System.out.print("Jumlah hewan yang akan diinput: ");
        int jumlah = input.nextInt();
        input.nextLine();

        if (jumlah <= 0) {
            System.out.println("Jumlah harus lebih dari 0!");
            input.close();
            return;
        }

        // Array superclass untuk menampung objek subclass
        Hewan[] daftarHewan = new Hewan[jumlah];

        for (int i = 0; i < jumlah; i++) {

            System.out.println("\n--- Hewan ke-" + (i + 1) + " ---");

            System.out.print("Nama hewan: ");
            String nama = input.nextLine();

            String[] data = cariHewan(nama);

            if (data == null) {
                System.out.println("Hewan belum tersedia di sistem!");
                i--;
                continue;
            }

            // Data otomatis dari katalog
            String jenisMakanan = data[1];
            String jenisRas = data[2];
            String gerak = data[3];

            System.out.println("Jenis makanan: " + jenisMakanan + " ");
            System.out.println("Jenis ras    : " + jenisRas + " ");
            System.out.println("Jenis hewan  : Hewan "
                    + Character.toUpperCase(gerak.charAt(0))
                    + gerak.substring(1) + " ");

            System.out.print("Umur (tahun): ");
            int umur = input.nextInt();
            input.nextLine();

            System.out.print("Habitat: ");
            String habitat = input.nextLine();

            System.out.print("Keunikan hewan: ");
            String keunikan = input.nextLine();

            // Membuat objek menggunakan switch expression
            Hewan hewan = switch (gerak) {

                case "berjalan" -> new HewanBerjalan(
                        nama, habitat, umur,
                        jenisMakanan, jenisRas, keunikan
                );

                case "terbang" -> new HewanTerbang(
                        nama, habitat, umur,
                        jenisMakanan, jenisRas, keunikan
                );

                case "berenang" -> new HewanBerenang(
                        nama, habitat, umur,
                        jenisMakanan, jenisRas, keunikan
                );

                default -> throw new IllegalArgumentException(
                        "Jenis gerakan tidak ditemukan!"
                );
            };

            daftarHewan[i] = hewan;
        }

        // Menampilkan daftar hewan
        System.out.println("\n========== DAFTAR HEWAN ==========");

        for (Hewan h : daftarHewan) {
            h.info();
            h.bergerak();

            System.out.println("----------------------------------");
        }

        }
    }
}