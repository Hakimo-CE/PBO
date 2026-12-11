package Pertemuan_11;
import java.util.InputMismatchException;
import java.util.Scanner;

public class Soal_03 {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
        while (true) {
            try {
                System.out.print("Masukkan umur: ");
                int umur = sc.nextInt();
                System.out.println("Umur: " + umur);
                break;
            } catch (InputMismatchException e) {   // spesifik dulu
                System.out.println("Harus berupa angka!");
                sc.next();                         // buang input salah dari buffer
            } catch (Exception e) {                // umum paling akhir
                System.out.println("Terjadi error lain.");
                }
            }
        }
    }
}