package pertemuan_10;

public class HewanBerjalan extends Hewan {

    private String keunikan;

    public HewanBerjalan(String nama, String habitat, int umur,
            String jenisMakanan, String jenisRas, String keunikan) {

        super(nama, habitat, umur, jenisMakanan, jenisRas);
        this.keunikan = keunikan;
    }

    @Override
    public void bergerak() {
        catatLogGerak("Berjalan");

        System.out.println("Jenis Hewan   : Hewan Berjalan");
        System.out.println("Keunikan      : " + keunikan);
        System.out.println("Cara Bergerak : " + nama
                + " berjalan di " + getHabitat());
    }
}
