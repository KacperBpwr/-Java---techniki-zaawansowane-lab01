module archiveApp {
    requires archiveLib;
    requires javafx.fxml;
    requires javafx.controls;
    requires javafx.base;
    requires javafx.graphics;

    opens pl.edu.pwr.archive.app to javafx.fxml;
    exports pl.edu.pwr.archive.app;
}