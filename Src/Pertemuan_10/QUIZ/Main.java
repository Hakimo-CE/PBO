package QUIZ;

public class Main {

    // method static dengan parameter array bertipe superclass
    static void tampilkanSemua(Animal[] daftar) {
        System.out.printf("===== DAFTAR HEWAN (%d ekor) =====%n%n", daftar.length);

        for (Animal a : daftar) {
            a.info();         // versi info() mengikuti objek aslinya
            a.bergerak();     // memanggil terbang(), berjalan(), berenang() sesuai objek aslinya
            System.out.println();
        }
    }

    public static void main(String[] args) {

        // Array bertipe Animal (superclass), isinya objek subclass -> upcasting
        Animal[] daftar = {
            new Burung("Elang", 3000, 20),
            new Bebek("Bebek", 1, 300, 0),
            new Anjing("Anjing", 1000)
        };

        tampilkanSemua(daftar);
    }
}