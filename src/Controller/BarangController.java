package controller;

import model.Barang;
import model.BarangDAO;
import java.sql.SQLException;
import java.util.List;

public class BarangController {
    

    private final BarangDAO dao;

    public BarangController() throws SQLException {
        this.dao = new BarangDAO(); // tidak lagi error
    }

    public List<Barang> getAllBarang() throws SQLException {
        return dao.getAllBarang();
    }

    public void addBarang(String nama, int stok, double harga, String kategori) throws SQLException {
        Barang b = new Barang(0, nama, stok, harga, kategori);
        dao.addBarang(b);
    }
    
    public void addBarang(Barang b) throws SQLException {
    dao.addBarang(b);
    }

    public void updateBarang(int id, String nama, int stok, double harga, String kategori) throws SQLException {
        Barang b = new Barang(id, nama, stok, harga, kategori);
        dao.updateBarang(b);
    }

    public void deleteBarang(int id) throws SQLException {
        dao.deleteBarang(id);
    }

    public void keluarBarang(int idBarang, int jumlah) throws SQLException {
        dao.keluarBarang(idBarang, jumlah);
    }

    public List<Barang> searchBarang(String keyword) throws SQLException {
        return dao.searchBarang(keyword);
    }
}
