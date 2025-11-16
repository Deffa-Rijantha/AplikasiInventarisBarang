package model;

public class Transaksi {
    private int id;
    private int idBarang;
    private int jumlah;
    private String tanggal;

    public Transaksi(int id, int idBarang, int jumlah, String tanggal) {
        this.id = id;
        this.idBarang = idBarang;
        this.jumlah = jumlah;
        this.tanggal = tanggal;
    }

    public int getId() { return id; }
    public int getIdBarang() { return idBarang; }
    public int getJumlah() { return jumlah; }
    public String getTanggal() { return tanggal; }
}
