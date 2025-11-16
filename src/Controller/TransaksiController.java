package controller;

import model.Barang;
import model.BarangDAO;
import model.Transaksi;
import model.TransaksiDAO;

import java.sql.SQLException;
import java.time.LocalDate;
import java.util.List;

public class TransaksiController {

    private BarangDAO barangDAO = new BarangDAO();
    private TransaksiDAO transaksiDAO = new TransaksiDAO();

    // ================================
    //  BARANG KELUAR
    // ================================
    public void barangKeluar(int idBarang, int jumlah) throws SQLException {

        // Ambil data barang berdasarkan ID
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

        // Validasi stok cukup
        if (barangDipilih.getStok() < jumlah) {
            throw new SQLException("Stok tidak mencukupi!");
        }

        // Kurangi stok
        int stokBaru = barangDipilih.getStok() - jumlah;
        Barang barangUpdate = new Barang(
                barangDipilih.getId(),
                barangDipilih.getNama(),
                stokBaru,
                barangDipilih.getHarga(),
                barangDipilih.getKategori()
        );

        barangDAO.updateBarang(barangUpdate);

        // Tambahkan transaksi
        Transaksi trx = new Transaksi(
                0,
                idBarang,
                jumlah,
                LocalDate.now().toString()
        );
        transaksiDAO.addTransaksi(trx);
    }

    // ================================
    //  GET SEMUA TRANSAKSI
    // ================================
    public List<Transaksi> getAllTransaksi() throws SQLException {
        return transaksiDAO.getAllTransaksi();
    }
}
