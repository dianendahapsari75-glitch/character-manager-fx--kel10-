
package com.unpri.view;

import java.io.IOException;

import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;

public class MainView {

    public Parent loadView() throws IOException {
        FXMLLoader loader = new FXMLLoader(
            MainView.class.getResource("/com/unpri/primary.fxml")
        );

        return loader.load();
    }
}
