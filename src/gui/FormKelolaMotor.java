package gui;

import database.TipeMotorDAO;
import java.awt.*;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import model.TipeMotor;

public class FormKelolaMotor extends JFrame {
    private JTextField txtId, txtNama, txtMesin;
    private JTable table;
    private DefaultTableModel tableModel;
    private TipeMotorDAO dao = new TipeMotorDAO();

    public FormKelolaMotor() {
        setTitle("Kelola Data Tipe Motor");
        setSize(650, 450);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        JPanel formPanel = new JPanel(new GridLayout(4, 2, 10, 10));
        formPanel.setBorder(BorderFactory.createEmptyBorder(15, 15, 10, 15));

        formPanel.add(new JLabel("ID Motor (contoh: M04):"));
        txtId = new JTextField();
        formPanel.add(txtId);

        formPanel.add(new JLabel("Nama Motor:"));
        txtNama = new JTextField();
        formPanel.add(txtNama);

        formPanel.add(new JLabel("Jenis Mesin:"));
        txtMesin = new JTextField();
        formPanel.add(txtMesin);

        JPanel btnPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JButton btnSimpan = new JButton("Simpan");
        JButton btnUbah = new JButton("Ubah");
        JButton btnHapus = new JButton("Hapus");
        JButton btnReset = new JButton("Reset");

        btnSimpan.addActionListener(e -> {
            if (dao.insert(new TipeMotor(txtId.getText(), txtNama.getText(), txtMesin.getText()))) {
                loadData();
                resetForm();
                JOptionPane.showMessageDialog(this, "Data berhasil disimpan!");
            }
        });

        btnUbah.addActionListener(e -> {
            if (dao.update(new TipeMotor(txtId.getText(), txtNama.getText(), txtMesin.getText()))) {
                loadData();
                resetForm();
                JOptionPane.showMessageDialog(this, "Data berhasil diubah!");
            }
        });

        btnHapus.addActionListener(e -> {
            if (dao.delete(txtId.getText())) {
                loadData();
                resetForm();
                JOptionPane.showMessageDialog(this, "Data berhasil dihapus!");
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

        tableModel = new DefaultTableModel(new String[]{"ID Motor", "Nama Motor", "Jenis Mesin"}, 0);
        table = new JTable(tableModel);
        table.getSelectionModel().addListSelectionListener(e -> {
            int row = table.getSelectedRow();
            if (row >= 0) {
                txtId.setText(tableModel.getValueAt(row, 0).toString());
                txtNama.setText(tableModel.getValueAt(row, 1).toString());
                txtMesin.setText(tableModel.getValueAt(row, 2).toString());
            }
        });

        add(new JScrollPane(table), BorderLayout.CENTER);
        loadData();
    }

    private void loadData() {
        tableModel.setRowCount(0);
        for (TipeMotor m : dao.getAll()) {
            tableModel.addRow(new Object[]{m.getIdMotor(), m.getNamaMotor(), m.getJenisMesin()});
        }
    }

    private void resetForm() {
        txtId.setText("");
        txtNama.setText("");
        txtMesin.setText("");
    }
}
