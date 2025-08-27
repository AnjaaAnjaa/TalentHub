package com.talenthub;

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class MainFrame {

    private JFrame frame;

    public static void main(String[] args) {
        EventQueue.invokeLater(() -> {
            try {
                MainFrame window = new MainFrame();
                window.frame.setVisible(true);
            } catch (Exception e) {
                e.printStackTrace();
            }
        });
    }

    public MainFrame() {
        initialize();
    }

    private void initialize() {
        frame = new JFrame();
        frame.setBounds(100, 100, 450, 300);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.getContentPane().setLayout(null);

        JTextPane txtpnDobrodosli = new JTextPane();
        txtpnDobrodosli.setText("Dobrodošli na TalentHub");
        txtpnDobrodosli.setFont(new Font("Yu Gothic Medium", Font.PLAIN, 12));
        txtpnDobrodosli.setBackground(new Color(0, 255, 204));
        txtpnDobrodosli.setBounds(130, 20, 167, 33);
        txtpnDobrodosli.setEditable(false);
        frame.getContentPane().add(txtpnDobrodosli);

        JTextArea txtrFreelanceri = new JTextArea();
        txtrFreelanceri.setText("Freelanceri dobrodošli:");
        txtrFreelanceri.setEditable(false);
        txtrFreelanceri.setBounds(10, 77, 272, 27);
        frame.getContentPane().add(txtrFreelanceri);

        // Gumb Registracija
        JButton btnRegistracija = new JButton("Registriraj se");
        btnRegistracija.setBackground(new Color(51, 204, 204));
        btnRegistracija.setFont(new Font("Arial", Font.BOLD, 7));
        btnRegistracija.setBounds(10, 114, 100, 21);
        frame.getContentPane().add(btnRegistracija);

        btnRegistracija.addActionListener(e -> {
            DlgRegistracijaFreelancera dlg = new DlgRegistracijaFreelancera();
            dlg.setVisible(true);
        });

        // Gumb Prijava
        JButton btnPrijava = new JButton("Prijavi se");
        btnPrijava.setBackground(new Color(51, 204, 204));
        btnPrijava.setFont(new Font("Arial", Font.BOLD, 7));
        btnPrijava.setBounds(120, 114, 100, 21); 
        frame.getContentPane().add(btnPrijava);

        btnPrijava.addActionListener(e -> {
            PrijavaFreelancera dlg = new PrijavaFreelancera();
            dlg.setVisible(true);
        });

        JTextField txtTrazi = new JTextField("tražiš freelancera, mi ga imamo!");
        txtTrazi.setBounds(10, 169, 200, 19);
        frame.getContentPane().add(txtTrazi);

        JButton btnNadi = new JButton("Nađi freelancera!");
        btnNadi.addActionListener(new ActionListener() {
        	public void actionPerformed(ActionEvent e) {
                PretragaFreelancera dlg = new PretragaFreelancera();
                dlg.setVisible(true);
        	}
        });
        btnNadi.setBackground(new Color(0, 204, 153));
        btnNadi.setFont(new Font("Arial", Font.PLAIN, 8));
        btnNadi.setBounds(10, 198, 130, 21);
        frame.getContentPane().add(btnNadi);
    }
}
