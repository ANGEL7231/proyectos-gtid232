module pene.venancio.hola {
    requires javafx.controls;
    requires javafx.fxml;

    opens pene.venancio.hola to javafx.fxml;
    exports pene.venancio.hola;
}
