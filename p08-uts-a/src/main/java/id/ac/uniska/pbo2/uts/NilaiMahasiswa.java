/*
 * Nama : ISI_NAMA
 * NPM  : ISI_NPM
 */
package id.ac.uniska.pbo2.uts;

public class NilaiMahasiswa {

    private final String npm;
    private final String nama;
    private final int tugas;
    private final int uts;
    private final int uas;

    public NilaiMahasiswa(String npm, String nama, int tugas, int uts, int uas) {
        this.npm = npm;
        this.nama = nama;
        this.tugas = tugas;
        this.uts = uts;
        this.uas = uas;
    }

    public String getNpm() { return npm; }
    public String getNama() { return nama; }
    public int getTugas() { return tugas; }
    public int getUts() { return uts; }
    public int getUas() { return uas; }

    // 30% tugas + 30% UTS + 40% UAS
    public double hitungNilaiAkhir() {
        return (30 * tugas + 30 * uts + 40 * uas) / 100.0;
    }

    public String tentukanHuruf() {
        double akhir = hitungNilaiAkhir();
        if (akhir >= 80) return "A";
        if (akhir >= 75) return "B+";
        if (akhir >= 70) return "B";
        if (akhir >= 65) return "C+";
        if (akhir >= 60) return "C";
        if (akhir >= 40) return "D";
        return "E";
    }
}
