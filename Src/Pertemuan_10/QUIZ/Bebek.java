package QUIZ;

// Bebek: bisa terbang, berjalan, dan berenang
public class Bebek extends Animal {
    private int jarakTerbang;
    private int jarakJalan;
    private int jarakRenang;

    public Bebek(String nama, int jarakTerbang, int jarakJalan, int jarakRenang) {
        super(nama, "Udara, Darat, dan Air");
        this.jarakTerbang = jarakTerbang;
        this.jarakJalan = jarakJalan;
        this.jarakRenang = jarakRenang;
    }

    @Override
    public void terbang() {
        System.out.printf("  Terbang  : %d meter%n", jarakTerbang);
    }

    @Override
    public void berjalan() {
        System.out.printf("  Berjalan : %d meter%n", jarakJalan);
    }

    @Override
    public void berenang() {
        System.out.printf("  Berenang : %d meter%n", jarakRenang);
    }

    @Override
    public void bergerak() {
        super.bergerak();                        // memanggil bergerak() milik Animal
        System.out.println("  -> sambil mengepakkan sayap dan mengayuh kaki");
    }

    @Override
    protected void info() {
        super.info();
        System.out.println("Jenis   : peking");
    }
}