
module com.unpri {
    requires javafx.controls;
    requires javafx.fxml;

    exports com.unpri;
    exports com.unpri.model;

    opens com.unpri to javafx.fxml;
    opens com.unpri.model to javafx.base;
}
