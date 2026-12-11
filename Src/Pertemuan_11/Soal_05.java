package Pertemuan_11;
import java.util.InputMismatchException;
import java.util.Scanner;

public class Soal_05 {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            while (true) {
                try {
                    System.out.print("Masukkan bilangan a: ");
                    int a = sc.nextInt();
                    System.out.print("Masukkan bilangan b: ");
                    int b = sc.nextInt();

                    int hasil = a / b;
                    System.out.println("Hasil " + a + " / " + b + " = " + hasil);
                    break;   // berhasil, keluar dari loop
                } catch (InputMismatchException e) {
                    System.out.println("Input harus berupa bilangan bulat!");
                    sc.next();   // buang input salah dari buffer
                } catch (ArithmeticException e) {
                    System.out.println("Pembagian dengan nol tidak diperbolehkan!");
                } finally {
                    System.out.println("--- Proses pengecekan selesai ---");
                }
            }
        }
    }
}