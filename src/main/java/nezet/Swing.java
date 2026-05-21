package nezet;

import modell.TermekKezelo;

import javax.swing.*;
import java.awt.*;
import java.util.Arrays;
import java.util.Collections;

public class Swing extends JFrame {

    private static final String KIV_TERM  ="kiválasztot termék: ";
    private TermekKezelo modell;

    private JComboBox<String> cmbTermekek;
    private JLabel lbl;

    public Swing() {
        modell = new TermekKezelo();

        setTitle("Termékek");
        setSize(400,500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());
        ini();
        elhelyez();
    }

    private void ini() {
        cmbTermekek = new JComboBox<>(modell.termekNevek().toArray(new String[0]));
        cmbTermekek.addActionListener( e -> onKlikk());
        //cmbTermekek.setSelectedIndex(-1);
    }

    private void elhelyez() {
        /* fent */
        add(new JLabel("A legdrágább termék: " + modell.legdragabb()), BorderLayout.NORTH);

        /* bal */
        JPanel pnlBal = new JPanel(new FlowLayout());
        pnlBal.add(cmbTermekek);
        add(pnlBal, BorderLayout.WEST);

        /* közép */
        JTextArea txt = new JTextArea(modell.atlagArak().toString());
        txt.insert("Átlag árak:\n", 0);
        add(txt, BorderLayout.CENTER);

        /* lent */
        lbl = new JLabel(KIV_TERM);
        add(lbl, BorderLayout.SOUTH);
    }

    private void onKlikk() {
        String s = (String)cmbTermekek.getSelectedItem();
        lbl.setText(KIV_TERM + s);
    }
}
