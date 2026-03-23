module org.example.estoquefx {
    requires javafx.controls;
    requires javafx.fxml;


    opens org.example.estoquefx to javafx.fxml;
    exports org.example.estoquefx;
}