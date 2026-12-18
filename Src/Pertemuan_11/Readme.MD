# Soal 1 — Tebak Output (try, catch, finally)
Perhatikan potongan kode berikut. Tuliskan output lengkap yang akan muncul di console saat program dijalankan, lalu jelaskan singkat apakah baris "B" ikut tercetak atau tidak beserta alasannya.

## Output:
A
C
D
E

## Alasannya:

1. Array angka hanya punya 3 elemen dengan indeks valid 0, 1, dan 2. Mengakses angka[3] melebihi batas array.
2. Program mencetak "A" lebih dulu, karena baris itu dieksekusi sebelum error terjadi.
3. Saat angka[3] diakses, Java melempar ArrayIndexOutOfBoundsException. Eksekusi di dalam blok try langsung berhenti saat itu 4. juga, sehingga System.out.println("B") dilewati.
4. Alur loncat ke blok catch yang cocok dengan tipe exception tersebut, lalu mencetak "C".
5. Blok finally selalu dieksekusi, terjadi exception atau tidak, jadi "D" tercetak.
6. Exception sudah ditangani oleh catch, jadi program berlanjut normal ke baris setelah try-catch-finally dan mencetak "E".

# Soal 2 — Identifikasi Jenis Exception
Sebutkan nama class Exception di Java yang akan muncul pada masing-masing potongan kode berikut:

int hasil = 15 / 0;
String nama = null; System.out.println(nama.length());
int nilai = Integer.parseInt("sepuluh");
int[] data = {1, 2}; System.out.println(data[5]);


## Jawaban

1. **ArithmeticException**. Terjadi karena pembagian bilangan bulat dengan nol.
2. **NullPointerException**. Terjadi karena memanggil method `length()` pada variabel yang bernilai `null`.
3. **NumberFormatException**. Terjadi karena string "sepuluh" bukan angka yang valid, jadi tidak bisa diubah menjadi `int`.
4. **ArrayIndexOutOfBoundsException**. Terjadi karena indeks 5 di luar batas array (indeks valid hanya 0 dan 1).

# Soal 3 — Cari dan Perbaiki Bug (Debugging)
Kode di bawah ini bermaksud meminta input umur berupa angka secara berulang sampai valid. Namun terdapat 2 kesalahan pada kode tersebut. Temukan keduanya, jelaskan penyebabnya, lalu tulis versi perbaikannya.


```java
Scanner sc = new Scanner(System.in);
while (true) {
    try {
        System.out.print("Masukkan umur: ");
        int umur = sc.nextInt();
        break;
    } catch (Exception e) {
        System.out.println("Terjadi error lain.");
    }
}
```
# Penyebabnya

## Kesalahan 1 - Urutan catch terbalik (compile error)

Exception adalah superclass dari InputMismatchException. Karena catch (Exception e) ditaruh lebih dulu, ia sudah menangkap semua exception, sehingga catch (InputMismatchException e) di bawahnya tidak pernah bisa tercapai. Java menolak ini saat kompilasi:

error: exception InputMismatchException has already been caught

Perbaikan: taruh catch yang paling spesifik lebih dulu, Exception (yang paling umum) paling akhir.

## Kesalahan 2 - Input salah tidak dibuang dari buffer (infinite loop)

Saat sc.nextInt() gagal karena input bukan angka (misal "abc"), Scanner melempar InputMismatchException tetapi tidak mengonsumsi token tersebut. Token "abc" tetap ada di buffer. Saat loop berulang, nextInt() membaca "abc" yang sama lagi, gagal lagi, dan seterusnya, sehingga program terjebak loop tak berujung dan terus mencetak pesan error tanpa pernah menunggu input baru.

Perbaikan: di dalam catch (InputMismatchException e), buang input yang salah dengan sc.next() (atau sc.nextLine()).

# Kode Perbaikan
```java
import java.util.InputMismatchException;
import java.util.Scanner;

public class Soal3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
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
```

## Output:
```java
Masukkan umur: 20
Umur: 20
```

# Soal 4 — Penggunaan throw dan throws
Buatlah sebuah method public static void tarikSaldo(int saldo, int jumlah) throws Exception dengan ketentuan:

- Jika jumlah <= 0, lempar exception dengan pesan "Jumlah penarikan harus lebih dari 0".
- Jika jumlah > saldo, lempar exception dengan pesan "Saldo tidak mencukupi".
- Jika valid, tampilkan "Penarikan berhasil. Sisa saldo: " + (saldo - jumlah).
Kemudian panggil method tersebut dari main() di dalam blok try-catch (uji dengan kasus gagal, misalnya tarikSaldo(50000, 100000)) dan tampilkan pesan error menggunakan e.getMessage().

## Jawaban

```java

public class Soal4 {

    public static void tarikSaldo(int saldo, int jumlah) throws Exception {
        if (jumlah <= 0) {
            throw new Exception("Jumlah penarikan harus lebih dari 0");
        }
        if (jumlah > saldo) {
            throw new Exception("Saldo tidak mencukupi");
        }
        System.out.println("Penarikan berhasil. Sisa saldo: " + (saldo - jumlah));
    }

    public static void main(String[] args) {
        try {
            tarikSaldo(50000, 100000);   // kasus gagal
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
```
## Output:
```java
Error: Saldo tidak mencukupi
```

# Soal 5 — Praktik Ngoding (Multi-catch + Loop + finally)

Buat program Java sederhana yang meminta user memasukkan dua bilangan bulat a dan b melalui Scanner, lalu menampilkan hasil pembagian a / b. Ketentuan:

1. Tangani jika user memasukkan bukan angka (InputMismatchException).
2. Tangani jika b bernilai 0 (ArithmeticException).
3. Gunakan while (true) agar user diminta mengulang input sampai pembagian berhasil.
4. Gunakan blok finally untuk mencetak "--- Proses pengecekan selesai ---" pada setiap percobaan.

## jawaban
```java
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
```

## Output:
```java

Masukkan bilangan a: 10
Masukkan bilangan b: 5
Hasil 10 / 5 = 2
--- Proses pengecekan selesai ---
```