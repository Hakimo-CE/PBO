package QUIZ;

// Burung: bisa terbang dan berjalan
public class Burung extends Animal {
    private int jarakTerbang;
    private int jarakJalan;

    public Burung(String nama, int jarakTerbang, int jarakJalan) {
        super(nama, "Udara dan Darat");          // memanggil constructor Animal
        this.jarakTerbang = jarakTerbang;
        this.jarakJalan = jarakJalan;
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
    public void bergerak() {
        super.bergerak();                        // memanggil bergerak() milik Animal
        System.out.println("  -> sambil mengepakkan sayap");
    }

    @Override
    protected void info() {
        super.info();                            // memanggil info() milik Animal
        System.out.println("Jenis   : Elang jawa");    
    }
}