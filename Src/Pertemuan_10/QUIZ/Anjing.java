package QUIZ;

// Anjing: hanya berjalan (terbang dan berenang memakai bawaan Animal: tidak bisa)
public class Anjing extends Animal {
    private int jarakJalan;

    public Anjing(String nama, int jarakJalan) {
        super(nama, "Darat");
        this.jarakJalan = jarakJalan;
    }

    @Override
    public void berjalan() {
        System.out.printf("  Berjalan : %d meter%n", jarakJalan);
    }

    @Override
    public void bergerak() {
        super.bergerak();                        // memanggil bergerak() milik Animal
        System.out.println("  -> sambil menggonggong");
    }

    @Override
    protected void info() {
        super.info();
        System.out.println("Jenis   : Pug");
    }
}