module com.example.lab2week12 {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.example.lab2week12 to javafx.fxml;
    exports com.example.lab2week12;
}