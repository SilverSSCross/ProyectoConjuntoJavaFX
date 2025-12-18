package controller;


import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import session.AuthService;
import session.SimpleSessionService;
import usuario.Usuario;
import usuario.UsuarioRepository;
import util.DataProvider;
import util.JavaFXUtil;

import java.awt.event.KeyEvent;
import java.net.URL;
import java.util.Optional;
import java.util.ResourceBundle;

public class LoginController implements Initializable {
    //Login Data
    @FXML
    private TextField user_login;
    @FXML
    private PasswordField password_login;

    //Confirm
    @FXML
    private Button login_button;
    @FXML
    private Button volver_button;
    @FXML
    private Label error_label;


    //Login control
    private UsuarioRepository userRepo;
    private AuthService authService;


    public void initialize(URL location, ResourceBundle resources) {
        userRepo=new UsuarioRepository(DataProvider.getSessionFactory());
        authService=new AuthService(userRepo);
        login_button.setDefaultButton(true);
    }


    //Acceder
    public void iniciarSesion(ActionEvent actionEvent) {
        //Se hace la comprobacion
        Optional<Usuario>usuario=authService.validarUsuario(user_login.getText(),password_login.getText());
        if (usuario.isPresent()){
            SimpleSessionService.getInstance().login(usuario.get());
        //Hacer el check del inicio
            JavaFXUtil.setScene("/view/usuario/main-view.fxml");
            System.out.println(usuario.get());
        } else {
            error_label.setText("Usuario no encontrado");
        }
    }

    //Boton volver
    public void volverButton(ActionEvent event) {
        System.exit(0);
    }
}
