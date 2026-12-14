package gui;

import database.KerusakanDAO;
import java.awt.*;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import model.Kerusakan;

public class FormKelolaKerusakan extends JFrame {
    private JTextField txtId, txtIdMotor, txtNama, txtBiaya;
    private JTextArea txtDeskripsi, txtSolusi;
    private JTable table;
    private DefaultTableModel tableModel;
    private KerusakanDAO dao = new KerusakanDAO();

    public FormKelolaKerusakan() {
        setTitle("Kelola Data Kerusakan & Solusi");
        setSize(800, 560);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        JPanel formPanel = new JPanel(new GridLayout(7, 2, 8, 8));
        formPanel.setBorder(BorderFactory.createEmptyBorder(10, 15, 10, 15));

        formPanel.add(new JLabel("ID Kerusakan (contoh: K05):"));
        txtId = new JTextField();
        formPanel.add(txtId);

        formPanel.add(new JLabel("ID Motor (contoh: M01):"));
        txtIdMotor = new JTextField();
        formPanel.add(txtIdMotor);

        formPanel.add(new JLabel("Nama Kerusakan:"));
        txtNama = new JTextField();
        formPanel.add(txtNama);

        formPanel.add(new JLabel("Deskripsi:"));
        txtDeskripsi = new JTextArea(2, 20);
        formPanel.add(new JScrollPane(txtDeskripsi));

        formPanel.add(new JLabel("Solusi Perbaikan:"));
        txtSolusi = new JTextArea(2, 20);
        formPanel.add(new JScrollPane(txtSolusi));

        formPanel.add(new JLabel("Estimasi Biaya:"));
        txtBiaya = new JTextField();
        formPanel.add(txtBiaya);

        JPanel btnPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JButton btnSimpan = new JButton("Simpan");
        JButton btnUbah = new JButton("Ubah");
        JButton btnHapus = new JButton("Hapus");
        JButton btnReset = new JButton("Reset");

        btnSimpan.addActionListener(e -> {
            Kerusakan k = new Kerusakan(txtId.getText(), txtIdMotor.getText(), txtNama.getText(),
                txtDeskripsi.getText(), txtSolusi.getText(), txtBiaya.getText());
            if (dao.insert(k)) {
                loadData();
                resetForm();
                JOptionPane.showMessageDialog(this, "Data kerusakan disimpan!");
            }
        });

        btnUbah.addActionListener(e -> {
            Kerusakan k = new Kerusakan(txtId.getText(), txtIdMotor.getText(), txtNama.getText(),
                txtDeskripsi.getText(), txtSolusi.getText(), txtBiaya.getText());
            if (dao.update(k)) {
                loadData();
                resetForm();
                JOptionPane.showMessageDialog(this, "Data kerusakan diubah!");
            }
        });

        btnHapus.addActionListener(e -> {
            if (dao.delete(txtId.getText())) {
                loadData();
                resetForm();
                JOptionPane.showMessageDialog(this, "Data kerusakan dihapus!");
            }
        });

        btnReset.addActionListener(e -> resetForm());

        btnPanel.add(btnSimpan);
        btnPanel.add(btnUbah);
        btnPanel.add(btnHapus);
        btnPanel.add(btnReset);
        formPanel.add(new JLabel("Aksi:"));
        formPanel.add(btnPanel);

        add(formPanel, BorderLayout.NORTH);

        tableModel = new DefaultTableModel(new String[]{"ID", "ID Motor", "Nama Kerusakan", "Deskripsi", "Solusi", "Estimasi Biaya"}, 0);
        table = new JTable(tableModel);
        table.getSelectionModel().addListSelectionListener(e -> {
            int row = table.getSelectedRow();
            if (row >= 0) {
                txtId.setText(tableModel.getValueAt(row, 0).toString());
                txtIdMotor.setText(tableModel.getValueAt(row, 1).toString());
                txtNama.setText(tableModel.getValueAt(row, 2).toString());
                txtDeskripsi.setText(tableModel.getValueAt(row, 3).toString());
                txtSolusi.setText(tableModel.getValueAt(row, 4).toString());
                txtBiaya.setText(tableModel.getValueAt(row, 5).toString());
            }
        });

        add(new JScrollPane(table), BorderLayout.CENTER);
        loadData();
    }

    private void loadData() {
        tableModel.setRowCount(0);
        for (Kerusakan k : dao.getAll()) {
            tableModel.addRow(new Object[]{
                k.getIdKerusakan(), k.getIdMotor(), k.getNamaKerusakan(),
                k.getDeskripsi(), k.getSolusi(), k.getEstimasiBiaya()
            });
        }
    }

    private void resetForm() {
        txtId.setText("");
        txtIdMotor.setText("");
        txtNama.setText("");
        txtDeskripsi.setText("");
        txtSolusi.setText("");
        txtBiaya.setText("");
    }
}
