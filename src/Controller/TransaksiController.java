package controller;

import model.Barang;
import model.BarangDAO;
import model.Transaksi;
import model.TransaksiDAO;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.List;

public class TransaksiController {

    private BarangDAO barangDAO;
    private TransaksiDAO transaksiDAO;

    public TransaksiController() {
        try {
            barangDAO = new BarangDAO();
            transaksiDAO = new TransaksiDAO();
        } catch (SQLException e) {
            e.printStackTrace();
            System.out.println("Gagal inisialisasi DAO, cek koneksi database!");
        }
    }

    // Barang keluar
    public void barangKeluar(int idBarang, int jumlah) throws SQLException {
        // Ambil barang dari DAO
        Barang barangDipilih = null;
        for (Barang b : barangDAO.getAllBarang()) {
            if (b.getId() == idBarang) {
                barangDipilih = b;
                break;
            }
        }

        if (barangDipilih == null) {
            throw new SQLException("Barang tidak ditemukan!");
        }

        if (barangDipilih.getStok() < jumlah) {
            throw new SQLException("Stok tidak mencukupi!");
        }

        // Update stok baru
        int stokBaru = barangDipilih.getStok() - jumlah;
        Barang barangUpdate = new Barang(
                barangDipilih.getId(),
                barangDipilih.getNama(),
                stokBaru,
                barangDipilih.getHarga(),
                barangDipilih.getKategori()
        );
        barangDAO.updateBarang(barangUpdate);

        // Tambah transaksi keluar
        Transaksi trx = new Transaksi(
                0,
                idBarang,
                jumlah,
                LocalDate.now().toString()
        );
        transaksiDAO.addTransaksi(trx);
    }

    // Ambil semua transaksi untuk ditampilkan di JTable
    public List<Transaksi> getAllTransaksi() throws SQLException {
        return transaksiDAO.getAllTransaksi();
    }
}
