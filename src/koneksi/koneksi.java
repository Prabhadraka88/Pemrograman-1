package koneksi;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class koneksi {
    private static Connection koneksi;
    
    public static Connection getKoneksi() {
        if (koneksi == null) {
            try {
                // Sesuaikan nama database dengan punya kamu
                String url = "jdbc:mysql://localhost:3307/db_penjualan_sepatu";
                String user = "root"; // sesuaikan dengan user mysql kamu
                String password = "KaelzorVeloria"; // sesuaikan dengan password mysql kamu
                
                DriverManager.registerDriver(new com.mysql.cj.jdbc.Driver());
                koneksi = DriverManager.getConnection(url, user, password);
                System.out.println("Koneksi Database Berhasil!");
            } catch (SQLException e) {
                System.out.println("Koneksi Gagal: " + e.getMessage());
            }
        }
        return koneksi;
    }
}