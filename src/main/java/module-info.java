module com.example.sociallinkfx {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.example.sociallinkfx to javafx.fxml;
    exports com.example.sociallinkfx;
}