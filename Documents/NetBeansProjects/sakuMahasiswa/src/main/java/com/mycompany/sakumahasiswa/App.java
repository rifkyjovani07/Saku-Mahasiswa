package com.mycompany.sakumahasiswa;

import com.mycompany.sakumahasiswa.controller.KeuanganController;
import com.mycompany.sakumahasiswa.view.MainView;

import javafx.application.Application;
import javafx.stage.Stage;

/**
 * Kelas utama untuk menjalankan aplikasi SakuMahasiswa.
 */
public class App extends Application {

    /**
     * Menjalankan tampilan utama aplikasi.
     *
     * @param stage jendela utama JavaFX
     */
    @Override
    public void start(Stage stage) {
        KeuanganController controller = new KeuanganController();
        MainView view = new MainView(controller);

        view.tampilkan(stage);
    }

    /**
     * Titik awal program.
     *
     * @param args argumen dari command line
     */
    public static void main(String[] args) {
        launch(args);
    }
}
