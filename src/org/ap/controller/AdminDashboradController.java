package org.ap.controller;

import java.net.URL;
import java.util.ResourceBundle;

import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Label;

import org.ap.model.Usuario;
public class AdminDashboradController implements Initializable {

    @FXML
    private Label lblBienvenido;
    private Usuario usuarioActual;
    @Override
    public void initialize(URL url, ResourceBundle rb) {
    }

    public void iniciarUsuario(Usuario usuario) {
        this.usuarioActual = usuario;
        if (lblBienvenido != null && usuario != null) {
            lblBienvenido.setText(
                "Bienvenido administrador " + usuario.getUsername()
            );
        }
    }
}