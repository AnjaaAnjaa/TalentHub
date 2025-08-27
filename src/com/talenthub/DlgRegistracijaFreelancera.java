package com.talenthub;

import javax.swing.*;
import java.awt.*;

public class DlgRegistracijaFreelancera extends JDialog {
    private JTextField txtIme, txtPrezime, txtEmail, txtVjestine;
    private JPasswordField txtLozinka;

    public DlgRegistracijaFreelancera() {
        setTitle("Registracija freelancera");
        setBounds(100, 100, 400, 300);
        setLayout(new GridLayout(6, 2, 10, 10));

        add(new JLabel("Ime:"));
        txtIme = new JTextField();
        add(txtIme);

        add(new JLabel("Prezime:"));
        txtPrezime = new JTextField();
        add(txtPrezime);

        add(new JLabel("Email:"));
        txtEmail = new JTextField();
        add(txtEmail);

        add(new JLabel("Lozinka:"));
        txtLozinka = new JPasswordField();
        add(txtLozinka);

        add(new JLabel("Vještine:"));
        txtVjestine = new JTextField();
        add(txtVjestine);

        JButton btnSave = new JButton("Registriraj");
        add(btnSave);

        JButton btnCancel = new JButton("Odustani");
        add(btnCancel);

        btnSave.addActionListener(e -> {
            String ime = txtIme.getText();
            String prezime = txtPrezime.getText();
            String email = txtEmail.getText();
            String lozinka = new String(txtLozinka.getPassword());
            String vjestine = txtVjestine.getText();
            
            Database data = new Database();
            
            if (data.Registriraj(ime, prezime, email, lozinka, vjestine)) {
                JOptionPane.showMessageDialog(this, "Registracija uspješna!");
                dispose();
            } else {
                JOptionPane.showMessageDialog(this, "Greška kod registracije.");
            }
        });

        btnCancel.addActionListener(e -> dispose());
    }
}
