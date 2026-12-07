package com.mycompany.sakumahasiswa.model;

/**
 * Merepresentasikan transaksi pemasukan uang.
 * Merupakan turunan dari kelas Transaksi.
 */
public class Pemasukan extends Transaksi {

    /**
     * Membuat transaksi pemasukan.
     *
     * @param nominal nominal pemasukan
     * @param tanggal tanggal pemasukan
     * @param kategori sumber pemasukan
     * @param keterangan keterangan pemasukan
     */
    public Pemasukan(long nominal, String tanggal,
                     String kategori, String keterangan) {
        super(nominal, tanggal, kategori, keterangan);
    }

    /**
     * Mengembalikan jenis transaksi pemasukan.
     *
     * @return teks "PEMASUKAN"
     */
    @Override
    public String getJenis() {
        return "PEMASUKAN";
    }
}
