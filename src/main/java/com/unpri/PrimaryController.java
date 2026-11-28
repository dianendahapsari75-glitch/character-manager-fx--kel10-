
package com.unpri;

import com.unpri.model.Character;
import com.unpri.model.CharacterManager;
import com.unpri.model.CharacterType;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.Spinner;
import javafx.scene.control.SpinnerValueFactory;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;

public class PrimaryController {

    @FXML
    private TextField nameField;

    @FXML
    private ComboBox<CharacterType> typeComboBox;

    @FXML
    private Spinner<Integer> levelSpinner;

    @FXML
    private TableView<Character> characterTable;

    @FXML
    private TableColumn<Character, String> nameColumn;

    @FXML
    private TableColumn<Character, CharacterType> typeColumn;

    @FXML
    private TableColumn<Character, Integer> levelColumn;

    @FXML
    private TableColumn<Character, Integer> hpColumn;

    @FXML
    private TableColumn<Character, Integer> attackColumn;

    @FXML
    private Label statusLabel;

    private final CharacterManager characterManager =
            new CharacterManager();

    private final ObservableList<Character> characterList =
            FXCollections.observableArrayList();

    @FXML
    public void initialize() {

        typeComboBox.setItems(
                FXCollections.observableArrayList(CharacterType.values())
        );

        typeComboBox.setValue(CharacterType.WARRIOR);

        levelSpinner.setValueFactory(
                new SpinnerValueFactory.IntegerSpinnerValueFactory(
                        1, 99, 1
                )
        );

        nameColumn.setCellValueFactory(
                new PropertyValueFactory<>("name")
        );

        typeColumn.setCellValueFactory(
                new PropertyValueFactory<>("type")
        );

        levelColumn.setCellValueFactory(
                new PropertyValueFactory<>("level")
        );

        hpColumn.setCellValueFactory(
                new PropertyValueFactory<>("hitPoints")
        );

        attackColumn.setCellValueFactory(
                new PropertyValueFactory<>("attackPower")
        );

        characterTable.setItems(characterList);

        statusLabel.setText("Ready");
    }

    @FXML
    private void addCharacter() {

        String name = nameField.getText().trim();
        CharacterType type = typeComboBox.getValue();
        int level = levelSpinner.getValue();

        if (name.isEmpty()) {
            statusLabel.setText("Character name cannot be empty!");
            return;
        }

        if (type == null) {
            statusLabel.setText("Please select character type!");
            return;
        }

        if (characterManager.isNameTaken(name)) {
            statusLabel.setText("Character name already exists!");
            return;
        }

        try {
            Character character = new Character(name, type, level);

            characterManager.addCharacter(character);

            characterList.setAll(
                    characterManager.getAllCharacters()
            );

            nameField.clear();
            typeComboBox.setValue(CharacterType.WARRIOR);
            levelSpinner.getValueFactory().setValue(1);

            statusLabel.setText(
                    "Character successfully added!"
            );

        } catch (IllegalArgumentException e) {
            statusLabel.setText(e.getMessage());
        }
    }
}
