package Soal_01;
// Superclass: menyimpan nama hewan dan method suara() yang akan di-override
public class Hewan {
    protected String nama;

    public Hewan(String nama) {
        this.nama = nama;
    }

    public String getNama() {
        return nama;
    }

    // Method umum; isi sebenarnya ditentukan oleh masing-masing subclass
    public String suara() {
        return "(suara hewan)";
    }
}
