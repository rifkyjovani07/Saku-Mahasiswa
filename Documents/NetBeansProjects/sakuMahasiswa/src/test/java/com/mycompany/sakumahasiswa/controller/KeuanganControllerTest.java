package com.mycompany.sakumahasiswa.controller;

import java.nio.file.Path;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Pengujian unit untuk KeuanganController.
 */
public class KeuanganControllerTest {

    @TempDir
    Path tempDir;

    private KeuanganController controller;

    /**
     * Menyiapkan controller sebelum setiap pengujian.
     */
    @BeforeEach
    public void setUp() {
        controller = new KeuanganController(
                tempDir.resolve("transaksi.txt").toString()
        );
    }

    /**
     * Menguji penambahan pemasukan.
     */
    @Test
    public void testTambahPemasukan() {
        controller.tambahPemasukan(
                100000, "2026-12-05", "Uang saku"
        );

        assertEquals(100000, controller.hitungSaldo());
    }

    /**
     * Menguji penambahan pengeluaran.
     */
    @Test
    public void testTambahPengeluaran() {
        controller.tambahPemasukan(
                100000, "2026-12-05", "Uang saku"
        );

        controller.tambahPengeluaran(
                30000, "2026-12-05", "Makan"
        );

        assertEquals(70000, controller.hitungSaldo());
    }

    /**
     * Menguji penolakan nominal nol.
     */
    @Test
    public void testNominalNol() {
        assertThrows(
                IllegalArgumentException.class,
                () -> controller.tambahPemasukan(
                        0, "2026-12-05", "Uang saku"
                )
        );
    }

    /**
     * Menguji penolakan nominal negatif.
     */
    @Test
    public void testNominalNegatif() {
        assertThrows(
                IllegalArgumentException.class,
                () -> controller.tambahPemasukan(
                        -10000, "2026-12-05", "Uang saku"
                )
        );
    }

    /**
     * Menguji penolakan pengeluaran melebihi saldo.
     */
    @Test
    public void testSaldoTidakCukup() {
        assertThrows(
                IllegalArgumentException.class,
                () -> controller.tambahPengeluaran(
                        50000, "2026-12-05", "Makan"
                )
        );
    }

    /**
     * Menguji pengambilan daftar transaksi.
     */
    @Test
    public void testDaftarTransaksi() {
        controller.tambahPemasukan(
                100000, "2026-12-05", "Uang saku"
        );

        assertEquals(1, controller.getDaftarTransaksi().size());
    }
    
 
/**
     * Menguji pemasukan dengan nominal minimum yang valid.
     */
@Test
void testPemasukanNominalMinimum() {
    controller.tambahPemasukan(
        1,
        "2026-12-05",
        "Lainnya",
        "Pemasukan nominal minimum"
    );

    assertEquals(1, controller.hitungSaldo());
}

 /**
     * Menguji pengeluaran yang sama persis dengan saldo.
     */
@Test
void testPengeluaranSamaDenganSaldo() {
    controller.tambahPemasukan(
        100000,
        "2026-12-05",
        "Uang Saku",
        "Pemasukan awal"
    );

    controller.tambahPengeluaran(
        100000,
        "2026-12-05",
        "Makanan",
        "Pengeluaran seluruh saldo"
    );

    assertEquals(0, controller.hitungSaldo());
}

}

