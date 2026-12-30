package id.ac.uniska.pbo2.siperpus.view;

import id.ac.uniska.pbo2.siperpus.model.Anggota;
import id.ac.uniska.pbo2.siperpus.model.BarisLaporan;
import id.ac.uniska.pbo2.siperpus.model.Buku;
import java.time.LocalDate;
import java.util.List;
import javax.swing.JButton;
import javax.swing.JOptionPane;
import javax.swing.ListSelectionModel;

/**
 * 
 *
 * @author Elvira
 */
public class PanelPeminjaman extends javax.swing.JPanel {

    // Dibuat sebelum initComponents() karena dipakai sebagai model JTable
     private final BarisLaporanTableModel model = new BarisLaporanTableModel();
    
     /** Membuat panel baru. */
     public PanelPeminjaman() {
         initComponents();
    
          // Kode tambahan yang tidak tersedia di jendela Properties
          peminjamanBaruLabel.putClientProperty("FlatLaf.styleClass", "h4");
          belumKembaliLabel.putClientProperty("FlatLaf.styleClass", "h4");
          anggotaCombo.setRenderer(new PenampilPilihan());
          bukuCombo.setRenderer(new PenampilPilihan());
          tanggalPinjamField.putClientProperty("JTextField.placeholderText", "dd/mm/yyyy");
          tanggalKembaliField.putClientProperty("JTextField.placeholderText", "dd/mm/yyyy");
    
          peminjamanTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
          peminjamanTable.setDefaultRenderer(Long.class, new RupiahRenderer());
          peminjamanTable.getColumnModel().getColumn(0).setPreferredWidth(40);
          peminjamanTable.getColumnModel().getColumn(4).setPreferredWidth(220);
    
          // Tombol Kembalikan hanya aktif jika ada baris yang dipilih
          peminjamanTable.getSelectionModel().addListSelectionListener(
                  e -> kembalikanButton.setEnabled(peminjamanTable.getSelectedRow() >= 0));
     }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        atasPanel = new javax.swing.JPanel();
        peminjamanBaruLabel = new javax.swing.JLabel();
        formPanel = new javax.swing.JPanel();
        anggotaLabel = new javax.swing.JLabel();
        anggotaCombo = new javax.swing.JComboBox<>();
        tanggalPinjamLabel = new javax.swing.JLabel();
        tanggalPinjamField = new javax.swing.JTextField();
        bukuLabel = new javax.swing.JLabel();
        bukuCombo = new javax.swing.JComboBox<>();
        pinjamButton = new javax.swing.JButton();
        tengahPanel = new javax.swing.JPanel();
        belumKembaliLabel = new javax.swing.JLabel();
        tabelScroll = new javax.swing.JScrollPane();
        peminjamanTable = new javax.swing.JTable();
        bawahPanel = new javax.swing.JPanel();
        kembaliPanel = new javax.swing.JPanel();
        tanggalKembaliLabel = new javax.swing.JLabel();
        tanggalKembaliField = new javax.swing.JTextField();
        kembalikanButton = new javax.swing.JButton();
        statusLabel = new javax.swing.JLabel();
        setBorder(javax.swing.BorderFactory.createEmptyBorder(12, 12, 12, 12));
        setLayout(new java.awt.BorderLayout(0, 16));
        atasPanel.setLayout(new java.awt.BorderLayout(0, 6));
        peminjamanBaruLabel.setText("Peminjaman baru");
        atasPanel.add(peminjamanBaruLabel, java.awt.BorderLayout.NORTH);
        formPanel.setLayout(new java.awt.GridBagLayout());
        anggotaLabel.setText("Anggota");
        formPanel.add(anggotaLabel, new java.awt.GridBagConstraints(0, 0, 1, 1, 0.0, 0.0, 17, 0, new java.awt.Insets(4, 4, 4, 4), 0, 0));
        anggotaCombo.setModel(new javax.swing.DefaultComboBoxModel<>());
        formPanel.add(anggotaCombo, new java.awt.GridBagConstraints(1, 0, 1, 1, 1.0, 0.0, 17, 2, new java.awt.Insets(4, 4, 4, 4), 0, 0));
        tanggalPinjamLabel.setText("Tanggal pinjam");
        formPanel.add(tanggalPinjamLabel, new java.awt.GridBagConstraints(2, 0, 1, 1, 0.0, 0.0, 17, 0, new java.awt.Insets(4, 4, 4, 4), 0, 0));
        tanggalPinjamField.setColumns(10);
        formPanel.add(tanggalPinjamField, new java.awt.GridBagConstraints(3, 0, 1, 1, 0.0, 0.0, 17, 0, new java.awt.Insets(4, 4, 4, 4), 0, 0));
        bukuLabel.setText("Buku");
        formPanel.add(bukuLabel, new java.awt.GridBagConstraints(0, 1, 1, 1, 0.0, 0.0, 17, 0, new java.awt.Insets(4, 4, 4, 4), 0, 0));
        bukuCombo.setModel(new javax.swing.DefaultComboBoxModel<>());
        formPanel.add(bukuCombo, new java.awt.GridBagConstraints(1, 1, 1, 1, 1.0, 0.0, 17, 2, new java.awt.Insets(4, 4, 4, 4), 0, 0));
        pinjamButton.setText("Pinjam");
        formPanel.add(pinjamButton, new java.awt.GridBagConstraints(3, 1, 1, 1, 0.0, 0.0, 17, 0, new java.awt.Insets(4, 4, 4, 4), 0, 0));
        atasPanel.add(formPanel, java.awt.BorderLayout.CENTER);
        add(atasPanel, java.awt.BorderLayout.NORTH);
        tengahPanel.setLayout(new java.awt.BorderLayout(0, 6));
        belumKembaliLabel.setText("Buku yang belum dikembalikan");
        tengahPanel.add(belumKembaliLabel, java.awt.BorderLayout.NORTH);
        peminjamanTable.setModel(model);
        tabelScroll.setViewportView(peminjamanTable);
        tengahPanel.add(tabelScroll, java.awt.BorderLayout.CENTER);
        bawahPanel.setLayout(new java.awt.BorderLayout(0, 8));
        kembaliPanel.setLayout(new java.awt.FlowLayout(0, 8, 0));
        tanggalKembaliLabel.setText("Tanggal kembali");
        kembaliPanel.add(tanggalKembaliLabel);
        tanggalKembaliField.setColumns(10);
        kembaliPanel.add(tanggalKembaliField);
        kembalikanButton.setText("Kembalikan");
        kembalikanButton.setEnabled(false);
        kembaliPanel.add(kembalikanButton);
        bawahPanel.add(kembaliPanel, java.awt.BorderLayout.NORTH);
        statusLabel.setText(" ");
        bawahPanel.add(statusLabel, java.awt.BorderLayout.SOUTH);
        tengahPanel.add(bawahPanel, java.awt.BorderLayout.SOUTH);
        add(tengahPanel, java.awt.BorderLayout.CENTER);
    }// </editor-fold>//GEN-END:initComponents

    public JButton getPinjamButton() {
        return pinjamButton;
    }

    public JButton getKembalikanButton() {
        return kembalikanButton;
    }

    public void setTanggal(String teks) {
        tanggalPinjamField.setText(teks);
        tanggalKembaliField.setText(teks);
    }

    public String getTanggalPinjam() {
        return tanggalPinjamField.getText();
    }

    public String getTanggalKembali() {
        return tanggalKembaliField.getText();
    }

    public Anggota getAnggotaTerpilih() {
        return (Anggota) anggotaCombo.getSelectedItem();
    }

    public Buku getBukuTerpilih() {
        return (Buku) bukuCombo.getSelectedItem();
    }

    public BarisLaporan getPeminjamanTerpilih() {
        int b = peminjamanTable.getSelectedRow();
        return b < 0 ? null : model.get(peminjamanTable.convertRowIndexToModel(b));
    }

    public void tampilkanPilihan(List<Anggota> anggota, List<Buku> buku) {
        anggotaCombo.removeAllItems();
        anggota.forEach(anggotaCombo::addItem);
        bukuCombo.removeAllItems();
        buku.forEach(bukuCombo::addItem);
    }

    public void tampilkanPeminjamanAktif(List<BarisLaporan> data, LocalDate acuan) {
        model.setData(data, acuan);
        statusLabel.setText(" ");
    }

    public void tampilkanInfo(String pesan) {
        statusLabel.setText(pesan);
    }

    public boolean konfirmasi(String pertanyaan) {
        return JOptionPane.showConfirmDialog(this, pertanyaan, "Konfirmasi",
                JOptionPane.YES_NO_OPTION) == JOptionPane.YES_OPTION;
    }

    public void tampilkanKesalahan(String pesan) {
        JOptionPane.showMessageDialog(this, pesan, "Tidak Dapat Diproses", JOptionPane.ERROR_MESSAGE);
    }

    public void tampilkanPeringatan(String pesan) {
        JOptionPane.showMessageDialog(this, pesan, "Periksa Isian", JOptionPane.WARNING_MESSAGE);
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JPanel atasPanel;
    private javax.swing.JLabel peminjamanBaruLabel;
    private javax.swing.JPanel formPanel;
    private javax.swing.JLabel anggotaLabel;
    private javax.swing.JComboBox<Anggota> anggotaCombo;
    private javax.swing.JLabel tanggalPinjamLabel;
    private javax.swing.JTextField tanggalPinjamField;
    private javax.swing.JLabel bukuLabel;
    private javax.swing.JComboBox<Buku> bukuCombo;
    private javax.swing.JButton pinjamButton;
    private javax.swing.JPanel tengahPanel;
    private javax.swing.JLabel belumKembaliLabel;
    private javax.swing.JScrollPane tabelScroll;
    private javax.swing.JTable peminjamanTable;
    private javax.swing.JPanel bawahPanel;
    private javax.swing.JPanel kembaliPanel;
    private javax.swing.JLabel tanggalKembaliLabel;
    private javax.swing.JTextField tanggalKembaliField;
    private javax.swing.JButton kembalikanButton;
    private javax.swing.JLabel statusLabel;
    // End of variables declaration//GEN-END:variables
}
