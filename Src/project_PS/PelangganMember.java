package project_PS;

// SUBCLASS dari Pelanggan: pelanggan MEMBER dapat diskon tambahan
public class PelangganMember extends Pelanggan {

    public PelangganMember(String nama, String noHp) {
        super(nama, noHp);
    }

    @Override
    public String getTipe() {
        return "Member";
    }

    @Override
    public int getDiskonMember() {
        return 10;   // diskon tambahan 10% khusus member
    }
}