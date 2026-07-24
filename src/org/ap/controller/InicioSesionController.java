package org.ap.controller;

import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

import org.ap.dao.UsuarioDAO;
import org.ap.model.Usuario;
import org.ap.util.SecurityUtil;


public class InicioSesionController implements Initializable {

    @FXML
    private TextField txtUsuario;
    @FXML
    private PasswordField txtPassword;
    @FXML
    private Button btnIniciar;
    @FXML
    private Label lblMensaje;
    private UsuarioDAO usuarioDAO;
    
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        usuarioDAO = new UsuarioDAO();
        lblMensaje.setText("");
    }

    @FXML
    public void eventoInicioSecion(ActionEvent evento) {
        String username = txtUsuario.getText();
        String password = txtPassword.getText();

        if (username.isEmpty() || password.isEmpty()) {
            lblMensaje.setText("Por favor, complete todos sus datos.");
            return;
        }

        String passwordHash = SecurityUtil.hashSHA256(password);
        Usuario usuarioIniciado = usuarioDAO.iniciarSesion(username, passwordHash);
        if (usuarioIniciado != null) {
            lblMensaje.setText("Inicio correcto");
            abrirDashboard(usuarioIniciado);
   
        } else {
            lblMensaje.setText("Usuario o contraseña incorrectos");
        }

    }



    private void abrirDashboard(Usuario usuario) {
        String rutaFXML = "";
        String tituloDashboard = "";

        switch (usuario.getRol().toLowerCase()) {

            case "admin":
                rutaFXML = "/vista/AdminDashboradView.fxml";
                tituloDashboard = "Panel de Administración";
                break;
            case "empleado":

                rutaFXML = "/vista/EmpleadoDashboardView.fxml";
                tituloDashboard = "Panel de Empleado";

                break;
            default:
                lblMensaje.setText("Rol no reconocido.");
                return;
        }

        try {
            FXMLLoader cargadorFXML = new FXMLLoader(
                    getClass().getResource(rutaFXML)
            );
            Parent raiz = cargadorFXML.load();
            AdminDashboradController controlador =
                    cargadorFXML.getController();
            controlador.iniciarUsuario(usuario);
            Stage escenario = new Stage();
            escenario.setScene(new Scene(raiz));
            escenario.setTitle(tituloDashboard);
            escenario.show();



            Stage escenaActual =
                    (Stage) btnIniciar.getScene().getWindow();
            escenaActual.close();
        } catch (IOException e) {
            
            System.out.println(
                    "Error al cargar la vista: "
                    + rutaFXML
                    + " "
                    + e.getMessage()
            );
            lblMensaje.setText("Error interno al abrir la ventana.");
        }

    }

}