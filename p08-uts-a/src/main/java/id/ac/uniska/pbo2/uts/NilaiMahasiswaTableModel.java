/*
 * Nama : ISI_NAMA
 * NPM  : ISI_NPM
 */
package id.ac.uniska.pbo2.uts;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import javax.swing.table.AbstractTableModel;

public class NilaiMahasiswaTableModel extends AbstractTableModel {

    private final String[] namaKolom = {"NPM", "Nama", "Tugas", "UTS", "UAS", "Akhir", "Huruf"};
    private final List<NilaiMahasiswa> daftar = new ArrayList<>();

    @Override
    public int getRowCount() {
        return daftar.size();
    }

    @Override
    public int getColumnCount() {
        return namaKolom.length;
    }

    @Override
    public String getColumnName(int kolom) {
        return namaKolom[kolom];
    }

    @Override
    public Class<?> getColumnClass(int kolom) {
        return (kolom >= 2 && kolom <= 4) ? Integer.class : String.class;
    }

    @Override
    public Object getValueAt(int baris, int kolom) {
        NilaiMahasiswa m = daftar.get(baris);
        return switch (kolom) {
            case 0 -> m.getNpm();
            case 1 -> m.getNama();
            case 2 -> m.getTugas();
            case 3 -> m.getUts();
            case 4 -> m.getUas();
            case 5 -> String.format(Locale.forLanguageTag("id-ID"), "%.2f", m.hitungNilaiAkhir());
            default -> m.tentukanHuruf();
        };
    }

    public void tambah(NilaiMahasiswa m) {
        daftar.add(m);
        fireTableRowsInserted(daftar.size() - 1, daftar.size() - 1);
    }

    public boolean sudahAda(String npm) {
        return daftar.stream().anyMatch(m -> m.getNpm().equals(npm));
    }

    public double hitungRataRata() {
        return daftar.stream().mapToDouble(NilaiMahasiswa::hitungNilaiAkhir).average().orElse(0);
    }
}
