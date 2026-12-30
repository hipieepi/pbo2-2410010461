package id.ac.uniska.pbo2.siperpus.view;

import id.ac.uniska.pbo2.siperpus.model.BarisLaporan;
import id.ac.uniska.pbo2.siperpus.util.Format;
import java.time.LocalDate;
import java.util.List;
import javax.swing.table.AbstractTableModel;

/**
 * Tabel peminjaman.
 *
 * @author Elvira
 */
public class BarisLaporanTableModel extends AbstractTableModel {
    private static final String[] KOLOM = {"No", "NPM", "Nama", "Kode", "Judul", "Tgl Pinjam",
        "Jatuh Tempo", "Tgl Kembali", "Denda", "Status"};
    private List<BarisLaporan> data = List.of();
    private LocalDate acuan = LocalDate.now();

    public void setData(List<BarisLaporan> dataBaru, LocalDate tanggalAcuan) {
        data = List.copyOf(dataBaru);
        acuan = tanggalAcuan;
        fireTableDataChanged();
    }

    public BarisLaporan get(int baris) {
        return data.get(baris);
    }

    @Override
    public int getRowCount() {
        return data.size();
    }

    @Override
    public int getColumnCount() {
        return KOLOM.length;
    }

    @Override
    public String getColumnName(int k) {
        return KOLOM[k];
    }

    @Override
    public Class<?> getColumnClass(int k) {
        return k == 0 ? Integer.class : k == 8 ? Long.class : String.class;
    }

    @Override
    public Object getValueAt(int b, int k) {
        BarisLaporan r = data.get(b);
        return switch (k) {
            case 0 -> r.idPeminjaman();
            case 1 -> r.npm();
            case 2 -> r.namaAnggota();
            case 3 -> r.kodeBuku();
            case 4 -> r.judulBuku();
            case 5 -> Format.tanggal(r.tanggalPinjam());
            case 6 -> Format.tanggal(r.jatuhTempo());
            case 7 -> Format.tanggal(r.tanggalKembali());
            case 8 -> r.denda();
            default -> r.status(acuan);
        };
    }
}
