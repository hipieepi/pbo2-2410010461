/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package id.ac.uniska.pbo2.p11;

/**
 *
 * @author Elvira
 */
import java.sql.SQLException;

/**
 * Pelengkap latihan mandiri: mencoba menghapus anggota 2410010001 yang sudah punya riwayat
 * peminjaman. MySQL menolaknya karena foreign key fk_peminjaman_anggota.
 */
public class CobaHapusAnggotaTerpakai {

    public static void main(String[] args) {
        try {
            CrudAnggotaKonsol.hapusNpm("2410010001");
        } catch (SQLException e) {
            System.out.println("Penghapusan ditolak: " + e.getMessage());
        }
    }
}
