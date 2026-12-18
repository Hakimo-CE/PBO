package Soal_01;
// Subclass Anjing mewarisi Hewan (extends)
public class Anjing extends Hewan {

    public Anjing() {
        super("Anjing");
    }

    // Overriding method suara() milik Hewan
    @Override
    public String suara() {
        return "Guk guk";
    }
}
