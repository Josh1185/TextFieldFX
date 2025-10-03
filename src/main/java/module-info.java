module com.example.textfieldfx {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.example.textfieldfx to javafx.fxml;
    exports com.example.textfieldfx;
}