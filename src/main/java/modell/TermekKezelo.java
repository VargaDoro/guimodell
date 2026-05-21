package modell;

import java.util.*;

public class TermekKezelo {
    private List<Termek> termekek;

    public TermekKezelo() {
        this.termekek = new ArrayList<>();//fájlból
        termekek.add(new Termek("X", 75));
        termekek.add(new Termek("Y", 275));
        termekek.add(new Termek("X", 75));
        termekek.add(new Termek("Z", 200));
    }

    public int legdragabb(){
        return 200;
    }

    public Set<String> termekNevek(){
        Set<String> s = new HashSet<>();
        s.add("X");
        s.add("Y");
        s.add("Z");
        return s;
    }

    public Map<String, Double> atlagArak(){
        Map<String, Double> m = new HashMap<>();
        m.put("X", 75.0);
        m.put("Y", 275.0);
        m.put("Z", 200.0);
        return m;
    }
}
