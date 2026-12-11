public class Vrchol {
    private String nazev;

    public Vrchol(String nazev) {
        this.nazev = nazev;
    }

    public String getNazev() {
        return nazev;
    }

    public void setNazev(String nazev) {
        this.nazev = nazev;
    }


    @Override
    public String toString() {
        return nazev;
    }
}
