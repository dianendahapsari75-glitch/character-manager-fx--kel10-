package com.unpri;

import java.io.IOException;

import com.unpri.model.CharacterManager;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class CharacterManagerApp extends Application {

    // [start] method utama JavaFX, dipanggil otomatis setelah launch()
    @Override
    public void start(Stage stage) throws IOException {

        // 1. [Objek Model] buat Model dulu
        CharacterManager manager = new CharacterManager();

        // 2. [FXMLLoader] muat tampilan dari CharacterView.fxml
        FXMLLoader loader = new FXMLLoader(
            CharacterManagerApp.class.getResource("CharacterView.fxml")
        );
        Parent root = loader.load();

        // 3. [Dependency] ambil Controller lalu berikan Model ke Controller
        CharacterController controller = loader.getController();
        controller.setManager(manager);

        // 4. [Stage] tampilkan jendela
        stage.setTitle("Character Manager");
        stage.setScene(new Scene(root, 850, 600));
        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }
}