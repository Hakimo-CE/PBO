package QUIZ;

// SUPERCLASS
public class Animal {
    private String nama;          // private   : hanya bisa diakses lewat getNama()
    protected String habitat;     // protected : bisa dipakai oleh subclass

    public Animal(String nama, String habitat) {
        this.nama = nama;
        this.habitat = habitat;
    }

    public String getNama() {
        return nama;
    }

    // Kemampuan bawaan: tidak bisa. Subclass meng-override kemampuan yang dimilikinya.
    public void terbang() {
        System.out.println("  Terbang  : tidak bisa");
    }

    public void berjalan() {
        System.out.println("  Berjalan : tidak bisa");
    }

    public void berenang() {
        System.out.println("  Berenang : tidak bisa");
    }

    // method umum: memanggil ketiga kemampuan (versi yang jalan mengikuti objek aslinya)
    public void bergerak() {
        System.out.println(nama + " bergerak dengan cara:");
        terbang();
        berjalan();
        berenang();
    }

    protected void info() {
        System.out.println("Nama    : " + nama);
        System.out.println("Habitat : " + habitat);
    }
}