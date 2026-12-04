package Pertemuan_10;

public class HewanBerenang extends Hewan {

    private String keunikan;

    public HewanBerenang(String nama, String habitat, int umur,
            String jenisMakanan, String jenisRas, String keunikan) {

        super(nama, habitat, umur, jenisMakanan, jenisRas);
        this.keunikan = keunikan;
    }

    @Override
    public void bergerak() {
        super.catatLogGerak("Berenang");

        System.out.println("Jenis Hewan   : Hewan Berenang");
        System.out.println("Keunikan      : " + keunikan);
        System.out.println("Cara Bergerak : " + nama
                + " berenang di " + getHabitat());
    }
}
