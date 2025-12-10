module com.miproyecto.holajavafx {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.miproyecto.holajavafx to javafx.fxml;
    exports com.miproyecto.holajavafx;
}