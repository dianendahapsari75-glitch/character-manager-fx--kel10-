package com.unpri;

import com.unpri.model.Character;
import com.unpri.model.CharacterManager;
import com.unpri.model.CharacterType;

import javafx.fxml.FXML;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.Spinner;
import javafx.scene.control.SpinnerValueFactory;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;

public class CharacterController {

    // [@FXML] field ini disambungkan ke fx:id di CharacterView.fxml
    @FXML
    private TextField nameField;

    @FXML
    private ComboBox<CharacterType> typeComboBox;

    @FXML
    private Spinner<Integer> levelSpinner;

    @FXML
    private VBox characterList;

    @FXML
    private Label statusLabel;

    @FXML
    private Label totalLabel;

    @FXML
    private Label averageLevelLabel;

    // [Dependency] Model diberikan dari CharacterManagerApp lewat setManager()
    private CharacterManager manager;

    // [initialize] dipanggil otomatis oleh FXMLLoader setelah FXML dimuat
    @FXML
    public void initialize() {
        typeComboBox.getItems().setAll(CharacterType.values());

        levelSpinner.setValueFactory(
            new SpinnerValueFactory.IntegerSpinnerValueFactory(1, 99, 1)
        );
        // supaya level bisa diketik, jadi NumberFormatException bisa diuji
        levelSpinner.setEditable(true);

        statusLabel.setText("Ready");
    }

    public void setManager(CharacterManager manager) {
        this.manager = manager;
        refreshList();
    }

    // [Event handler] dipanggil saat tombol Save diklik (onAction="#handleSave")
    @FXML
    private void handleSave() {
        if (manager == null) {
            statusLabel.setText("Character Manager is not available.");
            return;
        }

        // [trim] bersihkan spasi di awal dan akhir input
        String name = nameField.getText().trim();

        // 1. validasi nama (hanya memeriksa, mengembalikan pesan)
        String validationMessage = validateName(name);
        if (validationMessage != null) {
            statusLabel.setText(validationMessage);
            return;
        }

        // 2. pesan ramah untuk nama duplikat, sebelum addCharacter
        if (manager.isNameTaken(name)) {
            statusLabel.setText("Name \"" + name + "\" is already used, please choose another name.");
            return;
        }

        // 3. baca level, [NumberFormatException] ditangkap kalau bukan angka
        int level;
        try {
            level = Integer.parseInt(levelSpinner.getEditor().getText().trim());
        } catch (NumberFormatException e) {
            statusLabel.setText("Level must be a whole number.");
            return;
        }

        CharacterType type = typeComboBox.getValue();

        // 4. buat karakter, aturan bisnis (role null, level 1-99) diperiksa oleh Model
        try {
            Character character = new Character(name, type, level);
            boolean added = manager.addCharacter(character);

            if (!added) {
                statusLabel.setText("Character could not be saved.");
                return;
            }

            kosongkanInput();
            refreshList();
            statusLabel.setText("Character successfully added!");

        } catch (IllegalArgumentException e) {
            // pesan datang dari konstruktor Character di Model
            statusLabel.setText(e.getMessage());
        }
    }

    // [Validasi] hanya memeriksa dan mengembalikan pesan, null artinya nama valid
    private String validateName(String name) {
        if (name == null || name.isEmpty()) {
            return "Character name cannot be empty.";
        }

        return null;
    }

    // [Event handler] tombol Reset: kosongkan input dan pesan, tanpa menyimpan
    @FXML
    private void handleReset() {
        kosongkanInput();
        statusLabel.setText("");
    }

    // Mengosongkan semua input di form
    private void kosongkanInput() {
        nameField.clear();
        typeComboBox.setValue(null);
        levelSpinner.getValueFactory().setValue(1);
        // teks editor di-set manual, karena kalau value sudah 1 teksnya tidak ikut berubah
        levelSpinner.getEditor().setText("1");
    }

    // Menggambar ulang kartu karakter dan status bar
    private void refreshList() {
        if (manager == null) {
            return;
        }

        characterList.getChildren().clear();

        // [Perulangan] satu kartu untuk tiap karakter
        for (Character character : manager.getAllCharacters()) {
            VBox card = new VBox(6);
            card.setStyle(
                "-fx-background-color: white;" +
                "-fx-padding: 12;" +
                "-fx-border-color: black;"
            );

            Label name = new Label(character.getName());
            name.setStyle("-fx-font-size: 16px; -fx-font-weight: bold;");

            Label type = new Label("Type: " + character.getType());
            Label level = new Label("Level: " + character.getLevel());
            Label hp = new Label("HP: " + character.getHitPoints());
            Label attack = new Label("Attack: " + character.getAttackPower());

            card.getChildren().addAll(name, type, level, hp, attack);
            characterList.getChildren().add(card);
        }

        // fitur kelompok: pesan saat daftar kosong
        if (manager.getTotalCharacters() == 0) {
            Label kosong = new Label("No characters yet. Fill the form on the left and click Save.");
            characterList.getChildren().add(kosong);
        }

        // status bar: angka dari Model, Controller tidak menghitung sendiri
        totalLabel.setText("Total Characters: " + manager.getTotalCharacters());
        averageLevelLabel.setText(
            String.format("Average Level: %.2f", manager.getAverageLevel())
        );
    }
}