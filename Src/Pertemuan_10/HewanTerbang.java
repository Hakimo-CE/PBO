package pertemuan_10;

public class HewanTerbang extends Hewan {

    private String keunikan;

    public HewanTerbang(String nama, String habitat, int umur,
            String jenisMakanan, String jenisRas, String keunikan) {

        super(nama, habitat, umur, jenisMakanan, jenisRas);
        this.keunikan = keunikan;
    }

    @Override
    public void bergerak() {
        catatLogGerak("Terbang");

        System.out.println("Jenis Hewan   : Hewan Terbang");
        System.out.println("Keunikan      : " + keunikan);
        System.out.println("Cara Bergerak : " + nama
                + " terbang di " + getHabitat());
    }
}
