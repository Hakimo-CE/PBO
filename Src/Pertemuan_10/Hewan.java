package pertemuan_10;

public class Hewan {

    // Public: Bisa diakses dari mana saja
    public String nama;

    // Private: Hanya bisa diakses dalam kelas Hewan
    private String habitat;
    private int umur;
    private String jenisMakanan;
    private String jenisRas;

    public Hewan(String nama, String habitat, int umur,
            String jenisMakanan, String jenisRas) {

        this.nama = nama;
        this.habitat = habitat;
        this.umur = umur;
        this.jenisMakanan = jenisMakanan;
        this.jenisRas = jenisRas;
    }

    // Getter
    public int getUmur() {
        return umur;
    }

    public String getHabitat() {
        return habitat;
    }

    public String getJenisMakanan() {
        return jenisMakanan;
    }

    public String getJenisRas() {
        return jenisRas;
    }

    // Method protected
    protected void catatLogGerak(String jenisGerakan) {
        System.out.println("[LOG INTERNAL] " + nama
                + " melakukan aktivitas: " + jenisGerakan
                + " di " + habitat);
    }

    // Method yang akan di-override
    public void bergerak() {
        catatLogGerak("bergerak umum");
    }

    public void info() {
        System.out.println("\nNama          : " + nama);
        System.out.println("Jenis Makanan : " + jenisMakanan);
        System.out.println("Jenis Ras     : " + jenisRas);
        System.out.println("Habitat       : " + habitat);
        System.out.println("Umur          : " + umur + " tahun");
    }
}