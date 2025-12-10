module Final_Fall2025_RavindraPatil {
	requires javafx.controls;
    requires javafx.fxml;
	requires java.sql;

    opens application to javafx.graphics, javafx.fxml;
    exports application;
}
