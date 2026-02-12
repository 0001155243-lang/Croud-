module com.example.croud {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;
    requires mysql.connector.j;

    opens com.example.croud to javafx.fxml;
    opens com.example.croud.controller to javafx.fxml;

    exports com.example.croud;
    exports com.example.croud.controller;
    exports com.example.croud.model;
}