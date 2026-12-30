package id.ac.uniska.pbo2.siperpus.model;

/**
 * Rekap peminjaman satu buku.
 *
 * @author Elvira
 */
public record RekapBuku(String kode, String judul, int jumlahPinjam, long totalDenda) {
}
