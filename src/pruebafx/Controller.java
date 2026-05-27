package pruebafx;

import dao.UsuarioDAO;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;

public class Controller {

    @FXML
    private TextField usuario;

    @FXML
    private PasswordField password;

    @FXML
    private Label mensaje;

    @FXML
    public void login() {

        String user = usuario.getText();
        String pass = password.getText();

        UsuarioDAO dao = new UsuarioDAO();

        String tipo = dao.login(user, pass);

        if (tipo != null) {

            mensaje.setText("Login correcto");

            if (tipo.equals("admin")) {
                PanelAdmin.mostrar(user);
            } else {
                PanelAlumno.mostrar(user);
            }

        } else {
            mensaje.setText("Usuario o contraseña incorrectos");
        }
    }
}