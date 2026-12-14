package gui;

import database.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;
import javax.swing.*;
import model.*;
import pakar.*;

public class FormDiagnosa extends JFrame {
    private JComboBox<TipeMotor> cbMotor;
    private JPanel panelGejala;
    private List<JCheckBox> checkBoxList = new ArrayList<>();
    private List<Gejala> daftarGejala;

    public FormDiagnosa() {
        setTitle("Form Diagnosa Kerusakan Motor");
        setSize(750, 520);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        JPanel topPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 15, 10));
        topPanel.add(new JLabel("Pilih Tipe Motor:"));
        cbMotor = new JComboBox<>();
        loadTipeMotor();
        topPanel.add(cbMotor);
        add(topPanel, BorderLayout.NORTH);

        panelGejala = new JPanel();
        panelGejala.setLayout(new BoxLayout(panelGejala, BoxLayout.Y_AXIS));
        panelGejala.setBorder(BorderFactory.createTitledBorder("Centang Gejala yang Dialami Motor Anda"));
        loadGejala();

        JScrollPane scrollPane = new JScrollPane(panelGejala);
        add(scrollPane, BorderLayout.CENTER);

        JPanel bottomPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 15, 10));
        JButton btnReset = new JButton("Reset Pilihan");
        btnReset.addActionListener(e -> checkBoxList.forEach(cb -> cb.setSelected(false)));

        JButton btnProses = new JButton("Proses Diagnosa");
        btnProses.setBackground(new Color(30, 58, 95));
        btnProses.setForeground(Color.WHITE);
        btnProses.addActionListener(e -> jalankanDiagnosa());

        bottomPanel.add(btnReset);
        bottomPanel.add(btnProses);
        add(bottomPanel, BorderLayout.SOUTH);
    }

    private void loadTipeMotor() {
        TipeMotorDAO dao = new TipeMotorDAO();
        for (TipeMotor m : dao.getAll()) {
            cbMotor.addItem(m);
        }
    }

    private void loadGejala() {
        GejalaDAO dao = new GejalaDAO();
        daftarGejala = dao.getAll();
        for (Gejala g : daftarGejala) {
            JCheckBox cb = new JCheckBox(g.getIdGejala() + " - " + g.getNamaGejala());
            cb.setActionCommand(g.getIdGejala());
            cb.setBorder(BorderFactory.createEmptyBorder(5, 10, 5, 10));
            checkBoxList.add(cb);
            panelGejala.add(cb);
        }
    }

    private void jalankanDiagnosa() {
        List<String> gejalaDipilih = new ArrayList<>();
        for (JCheckBox cb : checkBoxList) {
            if (cb.isSelected()) {
                gejalaDipilih.add(cb.getActionCommand());
            }
        }

        if (gejalaDipilih.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Silakan pilih minimal 1 gejala terlebih dahulu!");
            return;
        }

        TipeMotor motor = (TipeMotor) cbMotor.getSelectedItem();
        KerusakanDAO kerusakanDAO = new KerusakanDAO();
        AturanDAO aturanDAO = new AturanDAO();

        List<Kerusakan> daftarKerusakan = (motor != null)
            ? kerusakanDAO.getByMotor(motor.getIdMotor())
            : kerusakanDAO.getAll();
        if (daftarKerusakan.isEmpty()) {
            daftarKerusakan = kerusakanDAO.getAll();
        }

        MesinInferensi mesin = new MesinInferensi();
        List<HasilEvaluasi> hasil = mesin.prosesDiagnosa(gejalaDipilih, daftarKerusakan, aturanDAO.getAll());

        new HasilDiagnosa(hasil).setVisible(true);
    }
}
