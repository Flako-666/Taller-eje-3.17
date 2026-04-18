module com.studyflow.taller {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.desktop;


    opens com.studyflow.taller to javafx.fxml;
    exports com.studyflow.taller;
}