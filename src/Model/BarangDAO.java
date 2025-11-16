package model;

import database.DatabaseConnection;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class BarangDAO {
    private final Connection conn;
    public BarangDAO() throws SQLException {
    conn = DatabaseConnection.getConnection();
}



public List<Barang> getAllBarang() throws SQLException {
    List<Barang> list = new ArrayList<>();
    String sql = "SELECT * FROM barang";

    try (Connection conn = DatabaseConnection.getConnection();
         Statement stmt = conn.createStatement();
         ResultSet rs = stmt.executeQuery(sql)) {

        while (rs.next()) {
            list.add(new Barang(
                rs.getInt("id"),
                rs.getString("nama"),
                rs.getInt("stok"),
                rs.getDouble("harga"),
                rs.getString("kategori")
            ));
        }
    }
    return list;
}


public void addBarang(Barang b) throws SQLException {
    String sql = "INSERT INTO barang (nama, stok, harga, kategori) VALUES (?, ?, ?, ?)";

    try (Connection conn = DatabaseConnection.getConnection();
         PreparedStatement ps = conn.prepareStatement(sql)) {

        ps.setString(1, b.getNama());
        ps.setInt(2, b.getStok());
        ps.setDouble(3, b.getHarga());
        ps.setString(4, b.getKategori());
        ps.executeUpdate();
    }
}


public void updateBarang(Barang b) throws SQLException {
    String sql = "UPDATE barang SET nama=?, stok=?, harga=?, kategori=? WHERE id=?";

    try (Connection conn = DatabaseConnection.getConnection();
         PreparedStatement ps = conn.prepareStatement(sql)) {

        ps.setString(1, b.getNama());
        ps.setInt(2, b.getStok());
        ps.setDouble(3, b.getHarga());
        ps.setString(4, b.getKategori());
        ps.setInt(5, b.getId());
        ps.executeUpdate();
    }
}


public void deleteBarang(int id) throws SQLException {
    String sql = "DELETE FROM barang WHERE id=?";

    try (Connection conn = DatabaseConnection.getConnection();
         PreparedStatement ps = conn.prepareStatement(sql)) {

        ps.setInt(1, id);
        ps.executeUpdate();
    }
}


public List<Barang> searchBarang(String keyword) throws SQLException {
    List<Barang> list = new ArrayList<>();
    String sql = "SELECT * FROM barang WHERE nama LIKE ? OR kategori LIKE ?";

    try (Connection conn = DatabaseConnection.getConnection();
         PreparedStatement ps = conn.prepareStatement(sql)) {

        ps.setString(1, "%" + keyword + "%");
        ps.setString(2, "%" + keyword + "%");
        ResultSet rs = ps.executeQuery();

        while (rs.next()) {
            list.add(new Barang(
                rs.getInt("id"),
                rs.getString("nama"),
                rs.getInt("stok"),
                rs.getDouble("harga"),
                rs.getString("kategori")
            ));
        }
    }
    return list;
}

    public void keluarBarang(int idBarang, int jumlah) throws SQLException {
    // Kurangi stok
    String sqlUpdate = "UPDATE barang SET stok = stok - ? WHERE id=?";
    try (PreparedStatement ps = conn.prepareStatement(sqlUpdate)) {
        ps.setInt(1, jumlah);
        ps.setInt(2, idBarang);
        ps.executeUpdate();
    }

    // Tambah transaksi
    String sqlInsert = "INSERT INTO transaksi (id_barang, jumlah, tanggal) VALUES (?, ?, ?)";
    try (PreparedStatement ps = conn.prepareStatement(sqlInsert)) {
        ps.setInt(1, idBarang);
        ps.setInt(2, jumlah);
        ps.setString(3, java.time.LocalDate.now().toString());
        ps.executeUpdate();
    }
}
}
