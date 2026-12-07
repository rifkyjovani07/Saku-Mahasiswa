package com.mycompany.sakumahasiswa.controller  ;

import com.mycompany.sakumahasiswa.model.Transaksi;
import com.mycompany.sakumahasiswa.model.Pemasukan;
import com.mycompany.sakumahasiswa.model.Pengeluaran;
import com.mycompany.sakumahasiswa.service.FileHandler;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;

/**
 * Controller untuk mengatur transaksi dan perhitungan keuangan.
 * Controller menghubungkan model, penyimpanan data, dan view.
 */
public class KeuanganController {
    public static final String KATEGORI_DEFAULT = "Lainnya";
    private static final String FILE_DEFAULT = "transaksi.txt";
    public static final long ESTIMASI_TIDAK_TERSEDIA = -1;
    private final ArrayList<Transaksi> daftarTransaksi;
    private final FileHandler fileHandler;

    /**
     * Membuat controller menggunakan file penyimpanan default.
     */
    public KeuanganController() {
       this(FILE_DEFAULT);
    }

    /**
     * Membuat controller dan memuat transaksi dari file.
     *
     * @param namaFile nama file untuk menyimpan transaksi
     */
    public KeuanganController(String namaFile) {
        fileHandler = new FileHandler(namaFile);
        daftarTransaksi = fileHandler.bacaTransaksi();
    }

    /**
     * Menambahkan pemasukan dengan kategori default.
     *
     * @param nominal jumlah pemasukan
     * @param tanggal tanggal transaksi
     * @param keterangan keterangan transaksi
     */
    public void tambahPemasukan(long nominal, String tanggal,
            String keterangan) {
       tambahPemasukan(nominal, tanggal, KATEGORI_DEFAULT, keterangan);
    }

    /**
     * Menambahkan transaksi pemasukan.
     *
     * @param nominal jumlah pemasukan
     * @param tanggal tanggal transaksi
     * @param kategori kategori pemasukan
     * @param keterangan keterangan transaksi
     * @throws IllegalArgumentException jika data tidak valid
     */
    public void tambahPemasukan(long nominal, String tanggal,
            String kategori, String keterangan) {

        validasiTransaksi(nominal, tanggal, kategori, keterangan);

        daftarTransaksi.add(
                new Pemasukan(nominal, tanggal, kategori, keterangan)
        );

        fileHandler.simpanTransaksi(daftarTransaksi);
    }

    /**
     * Menambahkan pengeluaran dengan kategori default.
     *
     * @param nominal jumlah pengeluaran
     * @param tanggal tanggal transaksi
     * @param keterangan keterangan transaksi
     */
    public void tambahPengeluaran(long nominal, String tanggal,
            String keterangan) {
        tambahPengeluaran(nominal, tanggal, KATEGORI_DEFAULT, keterangan);
    }

    /**
     * Menambahkan transaksi pengeluaran.
     *
     * @param nominal jumlah pengeluaran
     * @param tanggal tanggal transaksi
     * @param kategori kategori pengeluaran
     * @param keterangan keterangan transaksi
     * @throws IllegalArgumentException jika data tidak valid
     * atau saldo tidak mencukupi
     */
    public void tambahPengeluaran(long nominal, String tanggal,
            String kategori, String keterangan) {

        validasiTransaksi(nominal, tanggal, kategori, keterangan);

        if (nominal > hitungSaldo()) {
            throw new IllegalArgumentException(
                    "Saldo tidak mencukupi!"
            );
        }

        daftarTransaksi.add(
                new Pengeluaran(nominal, tanggal, kategori, keterangan)
        );

        fileHandler.simpanTransaksi(daftarTransaksi);
    }

    /**
     * Memvalidasi data transaksi sebelum disimpan.
     *
     * @param nominal jumlah transaksi
     * @param tanggal tanggal transaksi
     * @param kategori kategori transaksi
     * @param keterangan keterangan transaksi
     * @throws IllegalArgumentException jika terdapat data tidak valid
     */
    private void validasiTransaksi(long nominal, String tanggal,
            String kategori, String keterangan) {

        if (nominal <= 0) {
            throw new IllegalArgumentException(
                    "Nominal harus lebih dari nol!"
            );
        }

        if (tanggal == null || tanggal.trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "Tanggal tidak boleh kosong!"
            );
        }

        if (kategori == null || kategori.trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "Kategori tidak boleh kosong!"
            );
        }

        if (keterangan == null || keterangan.trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "Keterangan tidak boleh kosong!"
            );
        }

        try {
            LocalDate.parse(tanggal);
        } catch (DateTimeParseException e) {
            throw new IllegalArgumentException(
                    "Format tanggal tidak valid!"
            );
        }
    }

    /**
     * Menghitung saldo berdasarkan seluruh transaksi.
     *
     * @return saldo akhir setelah pemasukan dan pengeluaran dihitung
     */
    public long hitungSaldo() {
        return hitungTotalPemasukan() - hitungTotalPengeluaran();
    }

    /**
     * Menghitung seluruh pemasukan.
     *
     * @return total pemasukan
     */
    public long hitungTotalPemasukan() {
        long total = 0;

        for (Transaksi transaksi : daftarTransaksi) {
            if (transaksi instanceof Pemasukan) {
                total += transaksi.getNominal();
            }
        }

        return total;
    }

    /**
     * Menghitung seluruh pengeluaran.
     *
     * @return total pengeluaran
     */
    public long hitungTotalPengeluaran() {
        long total = 0;

        for (Transaksi transaksi : daftarTransaksi) {
            if (transaksi instanceof Pengeluaran) {
                total += transaksi.getNominal();
            }
        }

        return total;
    }

    /**
     * Menghitung total pemasukan pada bulan dan tahun tertentu.
     *
     * @param bulan nomor bulan, mulai dari 1 sampai 12
     * @param tahun tahun transaksi
     * @return total pemasukan pada bulan tersebut
     */
    public long hitungPemasukanBulanan(int bulan, int tahun) {
        return hitungTransaksiBulanan(bulan, tahun, true);
    }

    /**
     * Menghitung total pengeluaran pada bulan dan tahun tertentu.
     *
     * @param bulan nomor bulan, mulai dari 1 sampai 12
     * @param tahun tahun transaksi
     * @return total pengeluaran pada bulan tersebut
     */
    public long hitungPengeluaranBulanan(int bulan, int tahun) {
        return hitungTransaksiBulanan(bulan, tahun, false);
    }
    
        /**
     * Menghitung selisih pemasukan dan pengeluaran pada bulan tertentu.
     *
     * @param bulan bulan yang direkap (1 - 12)
     * @param tahun tahun yang direkap
     * @return selisih pemasukan dikurangi pengeluaran
     */
    public long hitungSelisihBulanan(int bulan, int tahun) {
        return hitungPemasukanBulanan(bulan, tahun)
                - hitungPengeluaranBulanan(bulan, tahun);
    }

    /**
     * Menghitung transaksi berdasarkan jenis, bulan, dan tahun.
     *
     * @param bulan nomor bulan
     * @param tahun tahun transaksi
     * @param pemasukan true untuk pemasukan dan false untuk pengeluaran
     * @return total nominal transaksi yang sesuai
     */
    private long hitungTransaksiBulanan(int bulan, int tahun,
            boolean pemasukan) {

        if (bulan < 1 || bulan > 12) {
            throw new IllegalArgumentException(
                    "Bulan harus berada antara 1 sampai 12."
            );
        }

        long total = 0;

        for (Transaksi transaksi : daftarTransaksi) {
            try {
                LocalDate tanggal = LocalDate.parse(
                        transaksi.getTanggal()
                );

                boolean bulanSesuai =
                        tanggal.getMonthValue() == bulan
                        && tanggal.getYear() == tahun;

                boolean jenisSesuai =
                        pemasukan
                        ? transaksi instanceof Pemasukan
                        : transaksi instanceof Pengeluaran;

                if (bulanSesuai && jenisSesuai) {
                    total += transaksi.getNominal();
                }

            } catch (DateTimeParseException e) {
                // Lewati transaksi dengan format tanggal yang tidak valid.
            }
        }

        return total;
    }

    /**
     * Memperkirakan berapa hari saldo dapat bertahan.
     * Perhitungan menggunakan rata-rata pengeluaran harian
     * sejak tanggal pengeluaran paling awal sampai hari ini.
     *
     * @return perkiraan jumlah hari, atau -1 jika belum tersedia
     * data pengeluaran
     */
    public long estimasiKetahananSaldo() {
        long saldo = hitungSaldo();
        long totalPengeluaran = hitungTotalPengeluaran();

        if (totalPengeluaran == 0) {
           return ESTIMASI_TIDAK_TERSEDIA;
        }

        if (saldo <= 0) {
            return 0;
        }

        LocalDate tanggalAwal = null;

        for (Transaksi transaksi : daftarTransaksi) {
            if (transaksi instanceof Pengeluaran) {
                try {
                    LocalDate tanggal = LocalDate.parse(
                            transaksi.getTanggal()
                    );

                    if (tanggalAwal == null
                            || tanggal.isBefore(tanggalAwal)) {
                        tanggalAwal = tanggal;
                    }

                } catch (DateTimeParseException e) {
                    // Lewati tanggal yang tidak valid.
                }
            }
        }

        if (tanggalAwal == null) {
           return ESTIMASI_TIDAK_TERSEDIA;
        }

        LocalDate hariIni = LocalDate.now();

        long jumlahHari = ChronoUnit.DAYS.between(
                tanggalAwal, hariIni
        ) + 1;

        if (jumlahHari < 1) {
            jumlahHari = 1;
        }

        double rataRataPengeluaran =
                (double) totalPengeluaran / jumlahHari;

        return (long) Math.ceil(saldo / rataRataPengeluaran);
    }

    /**
     * Mengambil daftar transaksi.
     *
     * @return salinan daftar transaksi
     */
    public ArrayList<Transaksi> getDaftarTransaksi() {
        return new ArrayList<>(daftarTransaksi);
    }
}

