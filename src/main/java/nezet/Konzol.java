package nezet;

import modell.TermekKezelo;

import java.util.Map;
import java.util.TreeMap;
import java.util.TreeSet;

public class Konzol {
    private TermekKezelo modell;

    public Konzol() {
        modell = new TermekKezelo();
        System.out.println("legdrágább termék: " + modell.legdragabb());

        System.out.print("termékek ABC-ben: ");
        String s = "";
        TreeSet<String> ts = new TreeSet<>(modell.termekNevek());
        for (String termek : ts) {
            s += termek + "; ";
        }
        System.out.println(s.substring(0,s.length()-2));

        System.out.println("átlagárak termékenként ABC-ben: ");
        TreeMap<String, Double> tm = new TreeMap<>(modell.atlagArak());
        for (Map.Entry<String, Double> entry : tm.entrySet()) {
            System.out.println("%s: %6.2f".formatted(entry.getKey(), entry.getValue()));
        }
    }
}
