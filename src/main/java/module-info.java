module com.example.escritura.rapida {
    requires javafx.controls;
    requires javafx.fxml;
    requires javafx.media;

    opens com.example.escritura.rapida to javafx.fxml;
    opens com.example.escritura.rapida.view to javafx.fxml;
    opens com.example.escritura.rapida.controller to javafx.fxml;

    exports com.example.escritura.rapida;
    exports com.example.escritura.rapida.controller;
}