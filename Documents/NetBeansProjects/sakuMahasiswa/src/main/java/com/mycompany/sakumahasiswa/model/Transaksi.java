package com.mycompany.sakumahasiswa.model;

/**
 * Kelas dasar yang merepresentasikan transaksi keuangan.
 * Menyimpan nominal, tanggal, kategori, dan keterangan transaksi.
 */
public abstract class Transaksi {

    private long nominal;
    private String tanggal;
    private String kategori;
    private String keterangan;

    /**
     * Membuat objek transaksi baru.
     *
     * @param nominal nominal transaksi
     * @param tanggal tanggal transaksi
     * @param kategori kategori transaksi
     * @param keterangan keterangan transaksi
     */
    public Transaksi(long nominal, String tanggal,
                     String kategori, String keterangan) {
        this.nominal = nominal;
        this.tanggal = tanggal;
        this.kategori = kategori;
        this.keterangan = keterangan;
    }

    /**
     * Mengambil nominal transaksi.
     *
     * @return nominal transaksi
     */
    public long getNominal() {
        return nominal;
    }

    /**
     * Mengubah nominal transaksi.
     *
     * @param nominal nominal baru
     */
    public void setNominal(long nominal) {
        this.nominal = nominal;
    }

    /**
     * Mengambil tanggal transaksi.
     *
     * @return tanggal transaksi
     */
    public String getTanggal() {
        return tanggal;
    }

    /**
     * Mengubah tanggal transaksi.
     *
     * @param tanggal tanggal baru
     */
    public void setTanggal(String tanggal) {
        this.tanggal = tanggal;
    }

    /**
     * Mengambil kategori transaksi.
     *
     * @return kategori transaksi
     */
    public String getKategori() {
        return kategori;
    }

    /**
     * Mengubah kategori transaksi.
     *
     * @param kategori kategori baru
     */
    public void setKategori(String kategori) {
        this.kategori = kategori;
    }

    /**
     * Mengambil keterangan transaksi.
     *
     * @return keterangan transaksi
     */
    public String getKeterangan() {
        return keterangan;
    }

    /**
     * Mengubah keterangan transaksi.
     *
     * @param keterangan keterangan baru
     */
    public void setKeterangan(String keterangan) {
        this.keterangan = keterangan;
    }

    /**
     * Mengembalikan jenis transaksi.
     *
     * @return jenis transaksi
     */
    public abstract String getJenis();
}
