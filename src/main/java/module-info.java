module org.example.bisiesto {
    requires javafx.controls;
    requires javafx.fxml;


    opens org.example.bisiesto to javafx.fxml;
    exports org.example.bisiesto;
}