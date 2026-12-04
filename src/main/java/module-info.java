module com.example.dddd {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.example.dddd to javafx.fxml;
    exports com.example.dddd;
}