package controller;

import model.Barang;
import model.BarangDAO;
import java.sql.SQLException;
import java.util.List;

public class BarangController {

    private final BarangDAO dao;

    public BarangController() {
        this.dao = new BarangDAO();
    }

    /**
     * Ambil semua data barang.
     */
    public List<Barang> getAllBarang() throws SQLException {
        return dao.getAllBarang();
    }

    /**
     * Menambah barang baru.
     */
    public void addBarang(String nama, int stok, double harga, String kategori) throws SQLException {
        Barang b = new Barang(0, nama, stok, harga, kategori);
        dao.addBarang(b);
    }

    /**
     * Update barang.
     */
    public void updateBarang(int id, String nama, int stok, double harga, String kategori) throws SQLException {
        Barang b = new Barang(id, nama, stok, harga, kategori);
        dao.updateBarang(b);
    }

    /**
     * Hapus barang berdasarkan id.
     */
    public void deleteBarang(int id) throws SQLException {
        dao.deleteBarang(id); // panggil method DAO
    }
    
    public void keluarBarang(int idBarang, int jumlah) throws SQLException {
    dao.keluarBarang(idBarang, jumlah);
    }


    /**
     * Pencarian barang berdasarkan keyword (nama/kategori).
     */
    public List<Barang> searchBarang(String keyword) throws SQLException {
        return dao.searchBarang(keyword);
    }
}
