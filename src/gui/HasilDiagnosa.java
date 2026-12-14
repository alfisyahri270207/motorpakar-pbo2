package gui;

import java.awt.*;
import java.util.List;
import javax.swing.*;
import pakar.HasilEvaluasi;

public class HasilDiagnosa extends JFrame {

    public HasilDiagnosa(List<HasilEvaluasi> hasilList) {
        setTitle("Hasil Diagnosa Kerusakan Motor");
        setSize(680, 460);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        JTextArea txtHasil = new JTextArea();
        txtHasil.setEditable(false);
        txtHasil.setFont(new Font("Monospaced", Font.PLAIN, 13));
        txtHasil.setMargin(new Insets(15, 15, 15, 15));

        if (hasilList == null || hasilList.isEmpty()) {
            txtHasil.setText("Tidak ditemukan kerusakan yang cocok dengan kombinasi gejala yang dipilih.\nSilakan konsultasikan langsung dengan mekanik bengkel.");
        } else {
            StringBuilder sb = new StringBuilder();
            sb.append("=== HASIL ANALISA SISTEM PAKAR MOTOR MATIC ===\n\n");
            int rank = 1;
            for (HasilEvaluasi h : hasilList) {
                sb.append(String.format("%d. %s (Tingkat Kecocokan: %.1f%%)\n",
                    rank++, h.getKerusakan().getNamaKerusakan(), h.getPersentaseCocok()));
                sb.append("   Deskripsi      : ").append(h.getKerusakan().getDeskripsi()).append("\n");
                sb.append("   Solusi         : ").append(h.getKerusakan().getSolusi()).append("\n");
                sb.append("   Estimasi Biaya : ").append(h.getKerusakan().getEstimasiBiaya()).append("\n");
                sb.append("------------------------------------------------------------\n\n");
            }
            txtHasil.setText(sb.toString());
        }

        add(new JScrollPane(txtHasil), BorderLayout.CENTER);

        JButton btnTutup = new JButton("Tutup");
        btnTutup.addActionListener(e -> dispose());
        JPanel pBtn = new JPanel();
        pBtn.add(btnTutup);
        add(pBtn, BorderLayout.SOUTH);
    }
}
