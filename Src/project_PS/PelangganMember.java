package project_PS;

// [PERTEMUAN 8-9 - Inheritance] SUBCLASS dari Pelanggan (extends) -> Single Inheritance
public class PelangganMember extends Pelanggan {

    public PelangganMember(String nama, String noHp) {
        // [PERTEMUAN 8-9 - Inheritance] super(...) = memanggil constructor Pelanggan
        super(nama, noHp);
    }

    // [PERTEMUAN 10 - Polymorphism] OVERRIDING: menimpa getTipe() milik Pelanggan
    @Override
    public String getTipe() {
        return "Member";
    }

    // [PERTEMUAN 10 - Polymorphism] OVERRIDING: menimpa getDiskonMember() milik Pelanggan
    @Override
    public int getDiskonMember() {
        return 10;   // diskon tambahan 10% khusus member
    }
}