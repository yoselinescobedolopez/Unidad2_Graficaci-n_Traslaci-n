module com.yoselinsystems.traslacion {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires org.kordamp.bootstrapfx.core;

    opens com.yoselinsystems.traslacion to javafx.fxml;
    exports com.yoselinsystems.traslacion;
    exports com.yoselinsystems.traslacion.controller;
    opens com.yoselinsystems.traslacion.controller to javafx.fxml;
}