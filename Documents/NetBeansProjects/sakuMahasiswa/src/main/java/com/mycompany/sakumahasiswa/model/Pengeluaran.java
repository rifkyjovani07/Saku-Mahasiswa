package com.mycompany.sakumahasiswa.model;

/**
 * Merepresentasikan transaksi pengeluaran uang.
 * Merupakan turunan dari kelas Transaksi.
 */
public class Pengeluaran extends Transaksi {

    /**
     * Membuat transaksi pengeluaran.
     *
     * @param nominal nominal pengeluaran
     * @param tanggal tanggal pengeluaran
     * @param kategori kategori pengeluaran
     * @param keterangan keterangan pengeluaran
     */
    public Pengeluaran(long nominal, String tanggal,
                       String kategori, String keterangan) {
        super(nominal, tanggal, kategori, keterangan);
    }

    /**
     * Mengembalikan jenis transaksi pengeluaran.
     *
     * @return teks "PENGELUARAN"
     */
    @Override
    public String getJenis() {
        return "PENGELUARAN";
    }
}
