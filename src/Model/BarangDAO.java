package model;

import database.DatabaseConnection;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class BarangDAO {

    private final Connection conn;

    public BarangDAO() throws SQLException {
        this.conn = DatabaseConnection.getConnection(); // gunakan satu koneksi
    }

    // Ambil semua barang
    public List<Barang> getAllBarang() throws SQLException {
        List<Barang> list = new ArrayList<>();
        String sql = "SELECT * FROM barang";

        try (Statement stmt = conn.createStatement();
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

    // Tambah barang baru
    public void addBarang(Barang b) throws SQLException {
        String sql = "INSERT INTO barang (nama, stok, harga, kategori) VALUES (?, ?, ?, ?)";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, b.getNama());
            ps.setInt(2, b.getStok());
            ps.setDouble(3, b.getHarga());
            ps.setString(4, b.getKategori());
            ps.executeUpdate();
        }
    }

    // Update barang
    public void updateBarang(Barang b) throws SQLException {
        String sql = "UPDATE barang SET nama=?, stok=?, harga=?, kategori=? WHERE id=?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, b.getNama());
            ps.setInt(2, b.getStok());
            ps.setDouble(3, b.getHarga());
            ps.setString(4, b.getKategori());
            ps.setInt(5, b.getId());
            ps.executeUpdate();
        }
    }

    // Hapus barang
    public void deleteBarang(int id) throws SQLException {
        String sql = "DELETE FROM barang WHERE id=?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        }
    }

    // Cari barang
    public List<Barang> searchBarang(String keyword) throws SQLException {
        List<Barang> list = new ArrayList<>();
        String sql = "SELECT * FROM barang WHERE nama LIKE ? OR kategori LIKE ?";

        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, "%" + keyword + "%");
            ps.setString(2, "%" + keyword + "%");
            try (ResultSet rs = ps.executeQuery()) {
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
        }
        return list;
    }

    // Ambil stok barang berdasarkan id
    public int getStokBarang(int idBarang) throws SQLException {
        String sql = "SELECT stok FROM barang WHERE id=?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, idBarang);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt("stok");
                } else {
                    throw new SQLException("Barang dengan ID " + idBarang + " tidak ditemukan.");
                }
            }
        }
    }

    // Barang keluar
public void keluarBarang(int idBarang, int jumlah) throws SQLException {
    int stokSekarang = getStokBarang(idBarang);
    int stokBaru = stokSekarang - jumlah;

    // Update stok
    String sql = "UPDATE barang SET stok = ? WHERE id = ?";
    try (PreparedStatement ps = conn.prepareStatement(sql)) {
        ps.setInt(1, stokBaru);
        ps.setInt(2, idBarang);
        ps.executeUpdate();
    }

    // Simpan transaksi keluar
    String sqlTransaksi = "INSERT INTO transaksi (id_barang, jumlah, tanggal) VALUES (?, ?, ?)";
    try (PreparedStatement ps2 = conn.prepareStatement(sqlTransaksi)) {
        ps2.setInt(1, idBarang);
        ps2.setInt(2, jumlah);
        ps2.setString(3, java.time.LocalDate.now().toString());
        ps2.executeUpdate();
    }
}

}
