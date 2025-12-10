package com.datasoft.proyectoventas.productos;

import javafx.fxml.FXML;
import javafx.scene.control.Label;


public class ProductoController {
    @FXML
    private Label lblMensaje;

    @FXML
    protected  void btnGuardarClick(){
        lblMensaje.setText("Guardando Productos");
    }


}
