package Soal_01;
import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        try (Scanner input = new Scanner(System.in)) {

            System.out.println("1. Kucing");
            System.out.println("2. Anjing");
            System.out.print("Masukkan pilihan : ");

            int pilihan = input.nextInt();   // bisa melempar InputMismatchException

            Hewan hewan = null;
            if (pilihan == 1) {
                hewan = new Kucing();
            } else if (pilihan == 2) {
                hewan = new Anjing();
            }

            if (hewan != null) {
                // Runtime polymorphism
                System.out.println("Hewan yang dipilih : " + hewan.getNama());
                System.out.println("Suara hewan : " + hewan.suara());
            } else {
                System.out.println("Pilihan hewan tidak tersedia.");
            }

        } catch (InputMismatchException e) {
            System.out.println("Terjadi kesalahan!");
            System.out.println("Input harus berupa angka.");
        }
    }
}