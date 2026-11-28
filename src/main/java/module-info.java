module com.unpri {
    requires javafx.controls;
    requires javafx.fxml;

    opens com.unpri to javafx.fxml;
    exports com.unpri;
}
