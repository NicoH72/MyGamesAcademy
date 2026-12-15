module com.mygamesacademy.mygamesacademy {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.mygamesacademy.mygamesacademy to javafx.fxml;
    exports com.mygamesacademy.mygamesacademy;
}