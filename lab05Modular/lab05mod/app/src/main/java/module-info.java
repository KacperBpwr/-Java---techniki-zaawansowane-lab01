module app {
    requires javafx.base;
    requires javafx.controls;
    requires javafx.fxml;
    requires javafx.graphics;
    requires serviceloader.example;

    exports pl.edu.pwr.ZTJLab05.app;
    opens pl.edu.pwr.ZTJLab05.ui to javafx.fxml;

    uses ex.api.AnalysisService;
}