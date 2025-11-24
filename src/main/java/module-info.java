module com.example.mp_s27030 {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.example.mp_s27030 to javafx.fxml;
    exports com.example.mp_s27030;
    exports com.example.mp_s27030.Model;
    opens com.example.mp_s27030.Model to javafx.fxml;
    exports com.example.mp_s27030.Controllers;
    opens com.example.mp_s27030.Controllers to javafx.fxml;
}