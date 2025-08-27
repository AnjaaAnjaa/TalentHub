package com.talenthub;

import javax.swing.*;
import java.awt.*;

public class PrijavaFreelancera extends JDialog {
    private JTextField txtEmail;
    private JPasswordField txtLozinka;

    public PrijavaFreelancera() {
        setTitle("Prijava freelancera");
        setBounds(100, 100, 350, 200);
        setLayout(new GridLayout(3, 2, 10, 10));

        add(new JLabel("Email:"));
        txtEmail = new JTextField();
        add(txtEmail);

        add(new JLabel("Lozinka:"));
        txtLozinka = new JPasswordField();
        add(txtLozinka);

        JButton btnLogin = new JButton("Prijavi se");
        add(btnLogin);

        JButton btnCancel = new JButton("Odustani");
        add(btnCancel);

        btnLogin.addActionListener(e -> {
            String email = txtEmail.getText();
            String lozinka = new String(txtLozinka.getPassword());
            
            Database data = new Database();

            if (data.Prijava(email, lozinka)) {
                JOptionPane.showMessageDialog(this, "Prijava uspješna!");
                dispose();
            } else {
                JOptionPane.showMessageDialog(this, "Neispravan email ili lozinka.");
            }
        });

        btnCancel.addActionListener(e -> dispose());
    }
}
