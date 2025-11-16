package model;

import database.DatabaseConnection;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class TransaksiDAO {

    public void addTransaksi(Transaksi t) throws SQLException {
        String sql = "INSERT INTO transaksi (id_barang, jumlah, tanggal) VALUES (?, ?, ?)";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, t.getIdBarang());
            ps.setInt(2, t.getJumlah());
            ps.setString(3, t.getTanggal());
            ps.executeUpdate();
        }
    }

    public List<Transaksi> getAllTransaksi() throws SQLException {
        List<Transaksi> list = new ArrayList<>();

        String sql = "SELECT * FROM transaksi";

        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                list.add(new Transaksi(
                        rs.getInt("id"),
                        rs.getInt("id_barang"),
                        rs.getInt("jumlah"),
                        rs.getString("tanggal")
                ));
            }
        }
        return list;
    }
}
