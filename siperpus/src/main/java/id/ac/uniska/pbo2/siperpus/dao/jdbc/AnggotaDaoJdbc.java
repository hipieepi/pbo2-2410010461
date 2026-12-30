package id.ac.uniska.pbo2.siperpus.dao.jdbc;

import id.ac.uniska.pbo2.siperpus.config.Database;
import id.ac.uniska.pbo2.siperpus.dao.AnggotaDao;
import id.ac.uniska.pbo2.siperpus.dao.DataAksesException;
import id.ac.uniska.pbo2.siperpus.model.Anggota;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Implementasi AnggotaDao dengan MySQL.
 *
 * @author Elvira
 */
public class AnggotaDaoJdbc implements AnggotaDao {
    private static final String SELECT = "SELECT id, npm, nama, prodi, email FROM anggota ";

    @Override
    public Anggota tambah(Anggota a) {
        String sql = "INSERT INTO anggota (npm, nama, prodi, email) VALUES (?, ?, ?, ?)";
        try (Connection c = Database.buka();
                PreparedStatement ps = c.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            isi(ps, a);
            ps.executeUpdate();
            try (ResultSet k = ps.getGeneratedKeys()) {
                k.next();
                return new Anggota(k.getInt(1), a.npm(), a.nama(), a.prodi(), a.email());
            }
        } catch (SQLException e) {
            throw new DataAksesException("Anggota gagal disimpan.", e);
        }
    }

    @Override
    public void ubah(Anggota a) {
        String sql = "UPDATE anggota SET npm = ?, nama = ?, prodi = ?, email = ? WHERE id = ?";
        try (Connection c = Database.buka(); PreparedStatement ps = c.prepareStatement(sql)) {
            isi(ps, a);
            ps.setInt(5, a.id());
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new DataAksesException("Anggota gagal diubah.", e);
        }
    }

    @Override
    public void hapus(int id) {
        try (Connection c = Database.buka();
                PreparedStatement ps = c.prepareStatement("DELETE FROM anggota WHERE id = ?")) {
            ps.setInt(1, id);
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new DataAksesException("Anggota gagal dihapus.", e);
        }
    }

    @Override
    public Anggota cariId(int id) {
        return satu(query(SELECT + "WHERE id = ?", id));
    }

    @Override
    public Anggota cariNpm(String npm) {
        return satu(query(SELECT + "WHERE npm = ?", npm));
    }

    @Override
    public List<Anggota> semua() {
        return query(SELECT + "ORDER BY npm");
    }

    @Override
    public List<Anggota> cari(String kata) {
        String pola = "%" + kata + "%";
        return query(SELECT + "WHERE npm LIKE ? OR nama LIKE ? ORDER BY npm", pola, pola);
    }

    private void isi(PreparedStatement ps, Anggota a) throws SQLException {
        ps.setString(1, a.npm());
        ps.setString(2, a.nama());
        ps.setString(3, a.prodi());
        ps.setString(4, a.email());
    }

    private Anggota satu(List<Anggota> hasil) {
        return hasil.isEmpty() ? null : hasil.get(0);
    }

    private List<Anggota> query(String sql, Object... parameter) {
        try (Connection c = Database.buka(); PreparedStatement ps = c.prepareStatement(sql)) {
            for (int i = 0; i < parameter.length; i++) {
                ps.setObject(i + 1, parameter[i]);
            }
            try (ResultSet rs = ps.executeQuery()) {
                List<Anggota> hasil = new ArrayList<>();
                while (rs.next()) {
                    hasil.add(new Anggota(rs.getInt("id"), rs.getString("npm"), rs.getString("nama"),
                            rs.getString("prodi"), rs.getString("email")));
                }
                return hasil;
            }
        } catch (SQLException e) {
            throw new DataAksesException("Data anggota gagal dibaca.", e);
        }
    }
}
