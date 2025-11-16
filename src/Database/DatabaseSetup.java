package database;

import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;

public class DatabaseSetup {

    public static void main(String[] args) {

        String barang = "CREATE TABLE IF NOT EXISTS barang ("
                + "id INTEGER PRIMARY KEY AUTOINCREMENT,"
                + "nama TEXT NOT NULL,"
                + "stok INTEGER NOT NULL,"
                + "harga REAL NOT NULL,"
                + "kategori TEXT"
                + ");";


        String transaksi = "CREATE TABLE IF NOT EXISTS transaksi ("
                + "id INTEGER PRIMARY KEY AUTOINCREMENT,"
                + "id_barang INTEGER,"
                + "jumlah INTEGER,"
                + "tanggal TEXT,"
                + "FOREIGN KEY(id_barang) REFERENCES barang(id)"
                + ");";

        try (Connection conn = DatabaseConnection.getConnection(); 
             Statement stmt = conn.createStatement()) {

            stmt.execute(barang);
            stmt.execute(transaksi);

            System.out.println("Database berhasil dipersiapkan.");
        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
