/*
 * Nama : ISI_NAMA
 * NPM  : ISI_NPM
 */
package id.ac.uniska.pbo2.uts;

import com.formdev.flatlaf.FlatLightLaf;
import java.util.Locale;
import javax.swing.JTextField;
import javax.swing.SwingConstants;
import javax.swing.table.DefaultTableCellRenderer;

public class FormNilai extends javax.swing.JFrame {

    private final NilaiMahasiswaTableModel model = new NilaiMahasiswaTableModel();

    public FormNilai() {
        initComponents();
        tabelNilai.setModel(model);

        DefaultTableCellRenderer rataKanan = new DefaultTableCellRenderer();
        rataKanan.setHorizontalAlignment(SwingConstants.RIGHT);
        tabelNilai.getColumnModel().getColumn(5).setCellRenderer(rataKanan);

        beriPlaceholder(npmField, "10 digit angka");
        beriPlaceholder(tugasField, "0 sampai 100");
        beriPlaceholder(utsField, "0 sampai 100");
        beriPlaceholder(uasField, "0 sampai 100");

        // Enter = klik Simpan
        getRootPane().setDefaultButton(simpanButton);
        setSize(900, 450);
        setLocationRelativeTo(null);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {
        java.awt.GridBagConstraints gridBagConstraints;

        panelForm = new javax.swing.JPanel();
        panelTombol = new javax.swing.JPanel();
        npmLabel = new javax.swing.JLabel();
        npmField = new javax.swing.JTextField();
        namaLabel = new javax.swing.JLabel();
        namaField = new javax.swing.JTextField();
        tugasLabel = new javax.swing.JLabel();
        tugasField = new javax.swing.JTextField();
        utsLabel = new javax.swing.JLabel();
        utsField = new javax.swing.JTextField();
        uasLabel = new javax.swing.JLabel();
        uasField = new javax.swing.JTextField();
        pesanLabel = new javax.swing.JLabel();
        simpanButton = new javax.swing.JButton();
        bersihkanButton = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        tabelNilai = new javax.swing.JTable();
        ringkasanLabel = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Rekap Nilai Mahasiswa");

        panelForm.setLayout(new java.awt.GridBagLayout());

        npmLabel.setText("NPM");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 0;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.WEST;
        gridBagConstraints.insets = new java.awt.Insets(4, 6, 4, 6);
        panelForm.add(npmLabel, gridBagConstraints);

        npmField.setColumns(18);
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 1;
        gridBagConstraints.gridy = 0;
        gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.WEST;
        gridBagConstraints.insets = new java.awt.Insets(4, 6, 4, 6);
        panelForm.add(npmField, gridBagConstraints);

        namaLabel.setText("Nama");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 1;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.WEST;
        gridBagConstraints.insets = new java.awt.Insets(4, 6, 4, 6);
        panelForm.add(namaLabel, gridBagConstraints);

        namaField.setColumns(18);
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 1;
        gridBagConstraints.gridy = 1;
        gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.WEST;
        gridBagConstraints.insets = new java.awt.Insets(4, 6, 4, 6);
        panelForm.add(namaField, gridBagConstraints);

        tugasLabel.setText("Nilai Tugas");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 2;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.WEST;
        gridBagConstraints.insets = new java.awt.Insets(4, 6, 4, 6);
        panelForm.add(tugasLabel, gridBagConstraints);

        tugasField.setColumns(18);
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 1;
        gridBagConstraints.gridy = 2;
        gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.WEST;
        gridBagConstraints.insets = new java.awt.Insets(4, 6, 4, 6);
        panelForm.add(tugasField, gridBagConstraints);

        utsLabel.setText("Nilai UTS");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 3;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.WEST;
        gridBagConstraints.insets = new java.awt.Insets(4, 6, 4, 6);
        panelForm.add(utsLabel, gridBagConstraints);

        utsField.setColumns(18);
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 1;
        gridBagConstraints.gridy = 3;
        gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.WEST;
        gridBagConstraints.insets = new java.awt.Insets(4, 6, 4, 6);
        panelForm.add(utsField, gridBagConstraints);

        uasLabel.setText("Nilai UAS");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 4;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.WEST;
        gridBagConstraints.insets = new java.awt.Insets(4, 6, 4, 6);
        panelForm.add(uasLabel, gridBagConstraints);

        uasField.setColumns(18);
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 1;
        gridBagConstraints.gridy = 4;
        gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.WEST;
        gridBagConstraints.insets = new java.awt.Insets(4, 6, 4, 6);
        panelForm.add(uasField, gridBagConstraints);

        pesanLabel.setText(" ");
        pesanLabel.setForeground(new java.awt.Color(198, 40, 40));
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 5;
        gridBagConstraints.gridwidth = 2;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.WEST;
        gridBagConstraints.insets = new java.awt.Insets(4, 6, 4, 6);
        panelForm.add(pesanLabel, gridBagConstraints);

        panelTombol.setLayout(new java.awt.GridBagLayout());

        simpanButton.setText("Simpan");
        simpanButton.addActionListener(this::simpanButtonActionPerformed);
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 0;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.WEST;
        gridBagConstraints.insets = new java.awt.Insets(0, 0, 0, 8);
        panelTombol.add(simpanButton, gridBagConstraints);

        bersihkanButton.setText("Bersihkan");
        bersihkanButton.addActionListener(this::bersihkanButtonActionPerformed);
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 1;
        gridBagConstraints.gridy = 0;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.WEST;
        gridBagConstraints.insets = new java.awt.Insets(0, 0, 0, 8);
        panelTombol.add(bersihkanButton, gridBagConstraints);

        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 6;
        gridBagConstraints.gridwidth = 2;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.NORTHWEST;
        gridBagConstraints.weighty = 1.0;
        gridBagConstraints.insets = new java.awt.Insets(4, 6, 4, 6);
        panelForm.add(panelTombol, gridBagConstraints);

        getContentPane().add(panelForm, java.awt.BorderLayout.LINE_START);

        jScrollPane1.setViewportView(tabelNilai);

        getContentPane().add(jScrollPane1, java.awt.BorderLayout.CENTER);

        ringkasanLabel.setText("Jumlah mahasiswa: 0, rata-rata nilai akhir: 0,00");
        getContentPane().add(ringkasanLabel, java.awt.BorderLayout.PAGE_END);

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void simpanButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_simpanButtonActionPerformed
        simpanData();
    }//GEN-LAST:event_simpanButtonActionPerformed

    private void bersihkanButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_bersihkanButtonActionPerformed
        bersihkanForm();
    }//GEN-LAST:event_bersihkanButtonActionPerformed

    private void simpanData() {
        hapusPesan();
        String npm = npmField.getText().trim();
        String nama = namaField.getText().trim();

        if (!npm.matches("\\d{10}")) {
            tampilkanKesalahan(npmField, "NPM harus 10 digit angka");
            return;
        }
        if (model.sudahAda(npm)) {
            tampilkanKesalahan(npmField, "NPM " + npm + " sudah terdaftar");
            return;
        }
        if (nama.isEmpty()) {
            tampilkanKesalahan(namaField, "Nama wajib diisi");
            return;
        }

        Integer tugas = bacaNilai(tugasField, "Tugas");
        if (tugas == null) return;
        Integer uts = bacaNilai(utsField, "UTS");
        if (uts == null) return;
        Integer uas = bacaNilai(uasField, "UAS");
        if (uas == null) return;

        model.tambah(new NilaiMahasiswa(npm, nama, tugas, uts, uas));
        perbaruiRingkasan();
        bersihkanForm();
    }

    // null artinya isian tidak valid
    private Integer bacaNilai(JTextField field, String jenis) {
        String teks = field.getText().trim();
        if (teks.matches("\\d{1,3}") && Integer.parseInt(teks) <= 100) {
            return Integer.valueOf(teks);
        }
        tampilkanKesalahan(field, "Nilai " + jenis + " harus angka bulat 0 sampai 100");
        return null;
    }

    private void tampilkanKesalahan(JTextField field, String pesan) {
        pesanLabel.setText(pesan);
        field.putClientProperty("JComponent.outline", "error");
        field.requestFocusInWindow();
    }

    private void hapusPesan() {
        pesanLabel.setText(" ");
        for (JTextField field : daftarField()) {
            field.putClientProperty("JComponent.outline", null);
        }
    }

    private void bersihkanForm() {
        for (JTextField field : daftarField()) {
            field.setText("");
        }
        hapusPesan();
        npmField.requestFocusInWindow();
    }

    private void perbaruiRingkasan() {
        ringkasanLabel.setText(String.format(Locale.forLanguageTag("id-ID"),
                "Jumlah mahasiswa: %d, rata-rata nilai akhir: %.2f",
                model.getRowCount(), model.hitungRataRata()));
    }

    private JTextField[] daftarField() {
        return new JTextField[]{npmField, namaField, tugasField, utsField, uasField};
    }

    private void beriPlaceholder(JTextField field, String teks) {
        field.putClientProperty("JTextField.placeholderText", teks);
    }

    public static void main(String[] args) {
        FlatLightLaf.setup();
        java.awt.EventQueue.invokeLater(() -> new FormNilai().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton bersihkanButton;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTextField namaField;
    private javax.swing.JLabel namaLabel;
    private javax.swing.JTextField npmField;
    private javax.swing.JLabel npmLabel;
    private javax.swing.JPanel panelForm;
    private javax.swing.JPanel panelTombol;
    private javax.swing.JLabel pesanLabel;
    private javax.swing.JLabel ringkasanLabel;
    private javax.swing.JButton simpanButton;
    private javax.swing.JTable tabelNilai;
    private javax.swing.JTextField tugasField;
    private javax.swing.JLabel tugasLabel;
    private javax.swing.JTextField uasField;
    private javax.swing.JLabel uasLabel;
    private javax.swing.JTextField utsField;
    private javax.swing.JLabel utsLabel;
    // End of variables declaration//GEN-END:variables
}
