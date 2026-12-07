package com.mycompany.sakumahasiswa.view;

import com.mycompany.sakumahasiswa.controller.KeuanganController;
import com.mycompany.sakumahasiswa.model.Transaksi;

import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;

import java.text.NumberFormat;
import java.time.LocalDate;
import java.util.Locale;
import java.util.function.Function;

/**
 * Menampilkan antarmuka aplikasi SakuMahasiswa.
 * View bertanggung jawab menampilkan informasi dan menerima input pengguna.
 */
public class MainView {
    private static final double LEBAR_JENDELA = 1000;   
    private static final double TINGGI_JENDELA = 650;
    private static final int TAHUN_MIN = 2020;
    private static final int TAHUN_MAX = 2100;

    private static final String JENIS_PEMASUKAN = "Pemasukan";
    private static final String JENIS_PENGELUARAN = "Pengeluaran";

    private static final String GAYA_LATAR =
            "-fx-background-color: #f8fafc;";
    private static final String GAYA_JUDUL_APLIKASI =
            "-fx-font-size: 28px;"
            + "-fx-font-weight: bold;"
            + "-fx-text-fill: #1e3a8a;";
    private static final String GAYA_JUDUL_HALAMAN =
            "-fx-font-size: 18px; -fx-font-weight: bold;";
    private static final String GAYA_KARTU =
            "-fx-background-color: white;"
            + "-fx-background-radius: 12;"
            + "-fx-border-color: #e2e8f0;"
            + "-fx-border-radius: 12;"
            + "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.08), 8, 0, 0, 2);";
    private static final String GAYA_ANGKA_REKAP =
            "-fx-font-size: 20px; -fx-font-weight: bold; -fx-text-fill: ";
    private static final String WARNA_PEMASUKAN = "#16a34a;";
    private static final String WARNA_PENGELUARAN = "#dc2626;";
    private static final String WARNA_SELISIH = "#1e3a8a;";
    private static final String GAYA_TOMBOL =
            "-fx-background-color: #2563eb;"
            + "-fx-text-fill: white;"
            + "-fx-font-weight: bold;"
            + "-fx-background-radius: 8;"
            + "-fx-padding: 8 20 8 20;";

    private final KeuanganController controller;

    private final NumberFormat formatRupiah =
            NumberFormat.getCurrencyInstance(new Locale("id", "ID"));

    private Label labelSaldo;
    private Label labelPemasukan;
    private Label labelPengeluaran;
    private Label labelEstimasi;

    private TextField inputNominal;
    private DatePicker inputTanggal;
    private ComboBox<String> inputKategori;
    private TextField inputKeterangan;
    private ComboBox<String> inputJenis;

    private TableView<Transaksi> tabelTransaksi;

    /**
     * Membuat tampilan utama aplikasi.
     *
     * @param controller controller pengelolaan keuangan
     */
    public MainView(KeuanganController controller) {
        this.controller = controller;
    }

    /**
     * Menampilkan aplikasi pada stage utama.
     *
     * @param stage jendela utama JavaFX
     */
    public void tampilkan(Stage stage) {
        TabPane tabPane = new TabPane();

        Tab tabDashboard = new Tab("Dashboard", buatDashboard());
        Tab tabTransaksi = new Tab("Tambah Transaksi", buatFormTransaksi());
        Tab tabRiwayat = new Tab("Riwayat", buatRiwayat());
        Tab tabRekap = new Tab("Rekap Bulanan", buatRekap());

        tabDashboard.setClosable(false);
        tabTransaksi.setClosable(false);
        tabRiwayat.setClosable(false);
        tabRekap.setClosable(false);

        tabPane.getTabs().addAll(
                tabDashboard,
                tabTransaksi,
                tabRiwayat,
                tabRekap
        );

        BorderPane root = new BorderPane();
        root.setTop(buatHeader());
        root.setCenter(tabPane);
        root.setPadding(new Insets(15));
        root.setStyle(GAYA_LATAR);

        Scene scene = new Scene(root, LEBAR_JENDELA, TINGGI_JENDELA);

        stage.setTitle("SakuMahasiswa");
        stage.setScene(scene);
        stage.setMaximized(true);
        stage.show();

        perbaruiDashboard();
        perbaruiTabel();
    }

    /**
     * Membuat bagian header aplikasi.
     *
     * @return layout header
     */
    private VBox buatHeader() {
        Label judul = new Label("SakuMahasiswa");
        judul.setStyle(GAYA_JUDUL_APLIKASI);

        Label subjudul = new Label(
                "Aplikasi pencatatan keuangan mahasiswa"
        );

        VBox header = new VBox(5, judul, subjudul);
        header.setPadding(new Insets(10, 10, 20, 10));

        return header;
    }

    /**
     * Membuat label judul untuk sebuah halaman.
     *
     * @param teks teks judul
     * @return label judul yang sudah diberi gaya
     */
    private Label buatJudulHalaman(String teks) {
        Label judul = new Label(teks);
        judul.setStyle(GAYA_JUDUL_HALAMAN);
        return judul;
    }

    /**
     * Membuat halaman dashboard.
     *
     * @return layout dashboard
     */
    private VBox buatDashboard() {
        labelSaldo = new Label();
        labelPemasukan = new Label();
        labelPengeluaran = new Label();
        labelEstimasi = new Label();

        labelSaldo.setStyle("-fx-font-size: 25px; -fx-font-weight: bold;");

        VBox saldoBox = buatKartu("Saldo Saat Ini", labelSaldo);
        VBox pemasukanBox = buatKartu("Total Pemasukan", labelPemasukan);
        VBox pengeluaranBox = buatKartu("Total Pengeluaran", labelPengeluaran);
        VBox estimasiBox = buatKartu(
                "Perkiraan Ketahanan Saldo",
                labelEstimasi
        );

        HBox kartu = new HBox(
                15,
                saldoBox,
                pemasukanBox,
                pengeluaranBox,
                estimasiBox
        );

        VBox halaman = new VBox(20);
        halaman.setPadding(new Insets(20));
        halaman.getChildren().addAll(
                buatJudulHalaman("Ringkasan Keuangan"),
                kartu
        );

        return halaman;
    }

    /**
     * Membuat komponen kartu informasi dashboard.
     *
     * @param judul judul kartu
     * @param isi label informasi
     * @return layout kartu
     */
    private VBox buatKartu(String judul, Label isi) {
        Label labelJudul = new Label(judul);
        labelJudul.setStyle("-fx-font-weight: bold;");

        VBox kartu = new VBox(10, labelJudul, isi);
        kartu.setPadding(new Insets(20));
        kartu.setMinWidth(180);
        kartu.setStyle(GAYA_KARTU);

        return kartu;
    }

    /**
     * Membuat halaman form transaksi.
     *
     * @return layout form transaksi
     */
    private VBox buatFormTransaksi() {
        inputJenis = new ComboBox<>();
        inputJenis.getItems().addAll(JENIS_PEMASUKAN, JENIS_PENGELUARAN);
        inputJenis.setValue(JENIS_PEMASUKAN);

        inputNominal = new TextField();
        inputNominal.setPromptText("Masukkan nominal");

        inputTanggal = new DatePicker(LocalDate.now());

        inputKategori = new ComboBox<>();
        inputKategori.getItems().addAll(
                "Uang Saku",
                "Beasiswa",
                "Gaji",
                "Makanan",
                "Transportasi",
                "Pendidikan",
                "Hiburan",
                KeuanganController.KATEGORI_DEFAULT
        );
        inputKategori.setValue(KeuanganController.KATEGORI_DEFAULT);

        inputKeterangan = new TextField();
        inputKeterangan.setPromptText("Keterangan transaksi");

        Button tombolSimpan = new Button("Simpan Transaksi");
        tombolSimpan.setStyle(GAYA_TOMBOL);
        tombolSimpan.setOnAction(e -> prosesTransaksi());

        GridPane form = new GridPane();
        form.setHgap(15);
        form.setVgap(15);
        form.setPadding(new Insets(20));

        form.add(new Label("Jenis Transaksi"), 0, 0);
        form.add(inputJenis, 1, 0);

        form.add(new Label("Nominal"), 0, 1);
        form.add(inputNominal, 1, 1);

        form.add(new Label("Tanggal"), 0, 2);
        form.add(inputTanggal, 1, 2);

        form.add(new Label("Kategori"), 0, 3);
        form.add(inputKategori, 1, 3);

        form.add(new Label("Keterangan"), 0, 4);
        form.add(inputKeterangan, 1, 4);

        form.add(tombolSimpan, 1, 5);

        VBox halaman = new VBox(15);
        halaman.setPadding(new Insets(20));
        halaman.getChildren().addAll(
                buatJudulHalaman("Form Pencatatan Transaksi"),
                form
        );

        return halaman;
    }

    /**
     * Memproses input transaksi dari pengguna.
     */
    private void prosesTransaksi() {
        try {
            long nominal = Long.parseLong(
                    inputNominal.getText().trim()
            );

            String tanggal = inputTanggal.getValue() == null
                    ? null
                    : inputTanggal.getValue().toString();

            String kategori = inputKategori.getValue();
            String keterangan = inputKeterangan.getText().trim();

            if (JENIS_PEMASUKAN.equals(inputJenis.getValue())) {
                controller.tambahPemasukan(
                        nominal,
                        tanggal,
                        kategori,
                        keterangan
                );
            } else {
                controller.tambahPengeluaran(
                        nominal,
                        tanggal,
                        kategori,
                        keterangan
                );
            }

            tampilkanAlert(
                    Alert.AlertType.INFORMATION,
                    "Berhasil",
                    "Transaksi berhasil disimpan."
            );

            kosongkanInput();
            perbaruiDashboard();
            perbaruiTabel();

        } catch (NumberFormatException e) {
            tampilkanAlert(
                    Alert.AlertType.ERROR,
                    "Input Tidak Valid",
                    "Nominal harus diisi dengan angka."
            );

        } catch (IllegalArgumentException e) {
            tampilkanAlert(
                    Alert.AlertType.WARNING,
                    "Transaksi Gagal",
                    e.getMessage()
            );
        }
    }

    /**
     * Membuat kolom tabel yang menampilkan teks dari sebuah transaksi.
     *
     * @param judul judul kolom
     * @param pengambilNilai fungsi untuk mengambil teks dari transaksi
     * @return kolom tabel yang siap dipakai
     */
    private TableColumn<Transaksi, String> buatKolom(
            String judul,
            Function<Transaksi, String> pengambilNilai
    ) {
        TableColumn<Transaksi, String> kolom = new TableColumn<>(judul);
        kolom.setCellValueFactory(data ->
                new SimpleStringProperty(
                        pengambilNilai.apply(data.getValue())
                )
        );
        return kolom;
    }

    /**
     * Membuat halaman riwayat transaksi.
     *
     * @return layout riwayat transaksi
     */
    private VBox buatRiwayat() {
        tabelTransaksi = new TableView<>();

        tabelTransaksi.getColumns().addAll(
                buatKolom("Jenis", Transaksi::getJenis),
                buatKolom("Tanggal", Transaksi::getTanggal),
                buatKolom("Kategori", Transaksi::getKategori),
                buatKolom("Keterangan", Transaksi::getKeterangan),
                buatKolom(
                        "Nominal",
                        transaksi -> formatRupiah.format(
                                transaksi.getNominal()
                        )
                )
        );

        tabelTransaksi.setColumnResizePolicy(
                TableView.CONSTRAINED_RESIZE_POLICY
        );

        VBox halaman = new VBox(15);
        halaman.setPadding(new Insets(20));
        halaman.getChildren().addAll(
                buatJudulHalaman("Riwayat Transaksi"),
                tabelTransaksi
        );

        return halaman;
    }

    /**
     * Memperbarui data pada tabel transaksi.
     */
    private void perbaruiTabel() {
        if (tabelTransaksi == null) {
            return;
        }

        ObservableList<Transaksi> data =
                FXCollections.observableArrayList(
                        controller.getDaftarTransaksi()
                );

        tabelTransaksi.setItems(data);
    }

    /**
     * Membuat halaman rekap transaksi bulanan.
     *
     * @return layout rekap bulanan
     */
    private VBox buatRekap() {
        ComboBox<Integer> pilihanBulan = new ComboBox<>();
        pilihanBulan.getItems().addAll(
                1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12
        );

        pilihanBulan.setValue(LocalDate.now().getMonthValue());

        Spinner<Integer> pilihanTahun = new Spinner<>(
                TAHUN_MIN,
                TAHUN_MAX,
                LocalDate.now().getYear()
        );

        Label hasilPemasukan = new Label();
        Label hasilPengeluaran = new Label();
        Label hasilSelisih = new Label();

        Button tombolRekap = new Button("Tampilkan Rekap");
        tombolRekap.setStyle(GAYA_TOMBOL);

        tombolRekap.setOnAction(e -> {
            int bulan = pilihanBulan.getValue();
            int tahun = pilihanTahun.getValue();

            hasilPemasukan.setText(formatRupiah.format(
                    controller.hitungPemasukanBulanan(bulan, tahun)
            ));
            hasilPengeluaran.setText(formatRupiah.format(
                    controller.hitungPengeluaranBulanan(bulan, tahun)
            ));
            hasilSelisih.setText(formatRupiah.format(
                    controller.hitungSelisihBulanan(bulan, tahun)
            ));
        });

        GridPane form = new GridPane();
        form.setHgap(15);
        form.setVgap(15);
        form.setPadding(new Insets(20));

        form.add(new Label("Bulan"), 0, 0);
        form.add(pilihanBulan, 1, 0);

        form.add(new Label("Tahun"), 0, 1);
        form.add(pilihanTahun, 1, 1);

        form.add(tombolRekap, 1, 2);

        hasilPemasukan.setStyle(GAYA_ANGKA_REKAP + WARNA_PEMASUKAN);
        hasilPengeluaran.setStyle(GAYA_ANGKA_REKAP + WARNA_PENGELUARAN);
        hasilSelisih.setStyle(GAYA_ANGKA_REKAP + WARNA_SELISIH);

        HBox hasil = new HBox(
                15,
                buatKartu("Total Pemasukan", hasilPemasukan),
                buatKartu("Total Pengeluaran", hasilPengeluaran),
                buatKartu("Selisih", hasilSelisih)
        );

        hasil.setPadding(new Insets(20));

        VBox halaman = new VBox(
                15,
                buatJudulHalaman("Rekap Keuangan Bulanan"),
                form,
                hasil
        );

        halaman.setPadding(new Insets(20));

        return halaman;
    }

    /**
     * Memperbarui informasi pada dashboard.
     */
    private void perbaruiDashboard() {
        if (labelSaldo == null) {
            return;
        }

        labelSaldo.setText(
                formatRupiah.format(controller.hitungSaldo())
        );

        labelPemasukan.setText(
                formatRupiah.format(controller.hitungTotalPemasukan())
        );

        labelPengeluaran.setText(
                formatRupiah.format(controller.hitungTotalPengeluaran())
        );

        long estimasi = controller.estimasiKetahananSaldo();

        if (estimasi == KeuanganController.ESTIMASI_TIDAK_TERSEDIA) {
            labelEstimasi.setText("Belum tersedia");
        } else {
            labelEstimasi.setText(estimasi + " hari");
        }
    }

    /**
     * Mengosongkan input setelah transaksi berhasil disimpan.
     */
    private void kosongkanInput() {
        inputNominal.clear();
        inputTanggal.setValue(LocalDate.now());
        inputKategori.setValue(KeuanganController.KATEGORI_DEFAULT);
        inputKeterangan.clear();
        inputJenis.setValue(JENIS_PEMASUKAN);
    }

    /**
     * Menampilkan pesan kepada pengguna.
     *
     * @param jenis jenis alert
     * @param judul judul alert
     * @param pesan isi pesan
     */
    private void tampilkanAlert(
            Alert.AlertType jenis,
            String judul,
            String pesan
    ) {
        Alert alert = new Alert(jenis);
        alert.setTitle(judul);
        alert.setHeaderText(null);
        alert.setContentText(pesan);
        alert.showAndWait();
    }
}
