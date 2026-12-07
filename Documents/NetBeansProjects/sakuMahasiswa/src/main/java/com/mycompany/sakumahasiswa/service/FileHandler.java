package com.mycompany.sakumahasiswa.service;

import com.mycompany.sakumahasiswa.controller.KeuanganController;
import com.mycompany.sakumahasiswa.model.Transaksi;
import com.mycompany.sakumahasiswa.model.Pemasukan;
import com.mycompany.sakumahasiswa.model.Pengeluaran;

import java.io.*;
import java.util.ArrayList;

/**
 * Menangani proses penyimpanan dan pembacaan transaksi
 * menggunakan file teks.
 */
public class FileHandler {

    private final String namaFile;

    /**
     * Membuat FileHandler dengan nama file default.
     */
    public FileHandler() {
        this("transaksi.txt");
    }

    /**
     * Membuat FileHandler dengan nama file tertentu.
     *
     * @param namaFile nama file penyimpanan transaksi
     */
    public FileHandler(String namaFile) {
        this.namaFile = namaFile;
    }

    /**
     * Menyimpan seluruh transaksi ke dalam file.
     *
     * @param transaksi daftar transaksi yang akan disimpan
     */
    public void simpanTransaksi(ArrayList<Transaksi> transaksi) {
        try (BufferedWriter writer =
                     new BufferedWriter(new FileWriter(namaFile))) {

            for (Transaksi t : transaksi) {
                writer.write(
                    t.getJenis() + "|"
                    + t.getNominal() + "|"
                    + t.getTanggal() + "|"
                    + t.getKategori() + "|"
                    + t.getKeterangan()
                );
                writer.newLine();
            }

        } catch (IOException e) {
            System.out.println(
                "Gagal menyimpan transaksi: " + e.getMessage()
            );
        }
    }

    /**
     * Membaca transaksi yang tersimpan di dalam file.
     *
     * @return daftar transaksi yang berhasil dibaca
     */
    public ArrayList<Transaksi> bacaTransaksi() {
        ArrayList<Transaksi> daftarTransaksi = new ArrayList<>();
        File file = new File(namaFile);

        if (!file.exists()) {
            return daftarTransaksi;
        }

        try (BufferedReader reader =
                     new BufferedReader(new FileReader(file))) {

            String baris;

            while ((baris = reader.readLine()) != null) {
                String[] data = baris.split("\\|", 5);

                if (data.length == 4 || data.length == 5) {
                    String jenis = data[0];
                    long nominal = Long.parseLong(data[1]);
                    String tanggal = data[2];

                    String kategori;
                    String keterangan;

                    if (data.length == 5) {
                        kategori = data[3];
                        keterangan = data[4];
                    } else {
                        kategori = KeuanganController.KATEGORI_DEFAULT;
                        keterangan = data[3];
                    }

                    if (jenis.equals("PEMASUKAN")) {
                        daftarTransaksi.add(
                            new Pemasukan(
                                nominal, tanggal, kategori, keterangan
                            )
                        );
                    } else if (jenis.equals("PENGELUARAN")) {
                        daftarTransaksi.add(
                            new Pengeluaran(
                                nominal, tanggal, kategori, keterangan
                            )
                        );
                    }
                }
            }

        } catch (IOException | NumberFormatException e) {
            System.out.println(
                "Gagal membaca transaksi: " + e.getMessage()
            );
        }

        return daftarTransaksi;
    }
}
