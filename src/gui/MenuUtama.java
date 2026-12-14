package gui;

import java.awt.*;
import javax.swing.*;

public class MenuUtama extends JFrame {

    public MenuUtama() {
        setTitle("MotorPakar - Sistem Pakar Diagnosa Kerusakan Motor Matic");
        setSize(700, 450);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        JPanel headerPanel = new JPanel(new GridLayout(2, 1));
        headerPanel.setBackground(new Color(30, 58, 95));
        headerPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        JLabel lblTitle = new JLabel("SISTEM PAKAR DIAGNOSA KERUSAKAN MOTOR MATIC", SwingConstants.CENTER);
        lblTitle.setFont(new Font("SansSerif", Font.BOLD, 20));
        lblTitle.setForeground(Color.WHITE);

        JLabel lblSub = new JLabel("Identifikasi Kerusakan & Estimasi Biaya Perbaikan Berbasis Pengetahuan Pakar", SwingConstants.CENTER);
        lblSub.setFont(new Font("SansSerif", Font.PLAIN, 13));
        lblSub.setForeground(new Color(200, 220, 240));

        headerPanel.add(lblTitle);
        headerPanel.add(lblSub);
        add(headerPanel, BorderLayout.NORTH);

        JPanel menuPanel = new JPanel(new GridLayout(3, 1, 15, 15));
        menuPanel.setBorder(BorderFactory.createEmptyBorder(30, 120, 30, 120));

        JButton btnDiagnosa = new JButton("MULAI DIAGNOSA KERUSAKAN");
        btnDiagnosa.setFont(new Font("SansSerif", Font.BOLD, 15));
        btnDiagnosa.setBackground(new Color(46, 125, 50));
        btnDiagnosa.setForeground(Color.WHITE);
        btnDiagnosa.addActionListener(e -> new FormDiagnosa().setVisible(true));

        JButton btnKelolaMotor = new JButton("KELOLA DATA TIPE MOTOR");
        btnKelolaMotor.setFont(new Font("SansSerif", Font.BOLD, 14));
        btnKelolaMotor.addActionListener(e -> new FormKelolaMotor().setVisible(true));

        JButton btnKelolaKerusakan = new JButton("KELOLA DATA KERUSAKAN & SOLUSI");
        btnKelolaKerusakan.setFont(new Font("SansSerif", Font.BOLD, 14));
        btnKelolaKerusakan.addActionListener(e -> new FormKelolaKerusakan().setVisible(true));

        menuPanel.add(btnDiagnosa);
        menuPanel.add(btnKelolaMotor);
        menuPanel.add(btnKelolaKerusakan);
        add(menuPanel, BorderLayout.CENTER);

        JLabel footer = new JLabel("Tugas Pemrograman Berorientasi Objek 2 - MotorPakar", SwingConstants.CENTER);
        footer.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        add(footer, BorderLayout.SOUTH);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new MenuUtama().setVisible(true));
    }
}
