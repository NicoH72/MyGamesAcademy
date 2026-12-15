module com.mygamesacademy.mygamesacademy {

    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;

    opens com.mygamesacademy.mygamesacademy to javafx.fxml;
    opens com.mygamesacademy.mygamesacademy.controller to javafx.fxml;

    exports com.mygamesacademy.mygamesacademy;
}