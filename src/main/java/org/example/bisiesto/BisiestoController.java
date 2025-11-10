package org.example.bisiesto;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

public class BisiestoController {
    @FXML
    private TextField txtAnyo;

    @FXML
    private Label lblAnyo;

    private final BisiestoModel model = new BisiestoModel();

    public void onConvertirClick() {
        try {
            int anyo = Integer.parseInt(txtAnyo.getText());

            boolean esBisiesto = model.comprobarBisiesto(anyo);

            if(esBisiesto) {
                lblAnyo.setText("Es Bisiesto");
            }
            else {
                lblAnyo.setText("No es Bisiesto");
            }
        }
        catch(Exception e) {
            lblAnyo.setText("No es un número válido");
        }
    }
}
