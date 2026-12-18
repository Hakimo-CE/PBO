package Soal_01;
// Subclass Kucing mewarisi Hewan (extends)
public class Kucing extends Hewan {

    public Kucing() {
        super("Kucing");
    }

    // Overriding method suara() milik Hewan
    @Override
    public String suara() {
        return "Meong meong";
    }
}
