package modell;

public class Termek {
    private String nev;
    private int ar;

    public Termek(String nev, int ar) {
        this.nev = nev;
        this.ar = ar;
    }

    public String getNev() {
        return nev;
    }

    public int getAr() {
        return ar;
    }

    @Override
    public String toString() {
        return "Termek{" +
                "nev='" + nev + '\'' +
                ", ar=" + ar +
                '}';
    }
}
