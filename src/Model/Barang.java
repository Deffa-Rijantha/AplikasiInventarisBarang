package model;

public class Barang {
    private int id;
    private String nama;
    private int stok;
    private double harga;
    private String kategori;

    public Barang(int id, String nama, int stok, double harga, String kategori) {
        this.id = id;
        this.nama = nama;
        this.stok = stok;
        this.harga = harga;
        this.kategori = kategori;
    }

    public int getId() { return id; }
    public String getNama() { return nama; }
    public int getStok() { return stok; }
    public double getHarga() { return harga; }
    public String getKategori() { return kategori; }

    public void setNama(String nama) { this.nama = nama; }
    public void setStok(int stok) { this.stok = stok; }
    public void setHarga(double harga) { this.harga = harga; }
    public void setKategori(String kategori) { this.kategori = kategori; }
}
