package com.talenthub;

import javax.swing.*;
import java.awt.*;
import java.util.List;

public class PretragaFreelancera extends JDialog {
    private JTextField txtKriterij;
    private JTextArea txtRezultati;

    public PretragaFreelancera() {
        setTitle("Pretraga freelancera");
        setBounds(100, 100, 500, 400);
        setLayout(new BorderLayout(10, 10));

        JPanel top = new JPanel(new FlowLayout());
        txtKriterij = new JTextField(20);
        JButton btnSearch = new JButton("Pretraži");
        top.add(new JLabel("Unesi kriterij:"));
        top.add(txtKriterij);
        top.add(btnSearch);
        add(top, BorderLayout.NORTH);

        txtRezultati = new JTextArea();
        add(new JScrollPane(txtRezultati), BorderLayout.CENTER);

        btnSearch.addActionListener(e -> {
            String kriterij = txtKriterij.getText();
            Database data = new Database();
            List<Freelancer> rezultati = data.Pretrazi(kriterij);
            txtRezultati.setText("");
            for (Freelancer f : rezultati) {
                txtRezultati.append(f.ime + " " + f.prezime + "\n");
            }
            if (rezultati.isEmpty()) {
                txtRezultati.setText("Nema rezultata za: " + kriterij);
            }
        });
    }
}
