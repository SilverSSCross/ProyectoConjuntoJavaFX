package controller;

import copia.Copia;
import copia.CopiaRepository;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Spinner;
import javafx.scene.control.SpinnerValueFactory;
import session.SimpleSessionService;
import util.JavaFXUtil;

import java.net.URL;
import java.util.ResourceBundle;

public class ModificarController implements Initializable {
    //Datos modificados
    @FXML
    private ComboBox<String> estado_combo;
    @FXML
    private ComboBox<String> soporte_combo;

    //Botones
    @FXML
    private Button confirmar_button;
    @FXML
    private Button volver_button;

    //Datos
    private CopiaRepository copiaRepository;
    private Copia copiaSeleccionada= (Copia) SimpleSessionService.getInstance().getObject("copiaSeleccionada");


    public void initialize(URL location, ResourceBundle resources){
        setCombos();
        estado_combo.setPromptText(copiaSeleccionada.getStatus());
        soporte_combo.setPromptText(copiaSeleccionada.getPlatform());
    }


    //Funcion botones
    public void confirmarButton(ActionEvent actionEvent) {
        copiaSeleccionada.setStatus(estado_combo.getValue());
        copiaSeleccionada.setPlatform(soporte_combo.getValue());
        copiaRepository.save(copiaSeleccionada);
    }

    public void volverMenu(ActionEvent actionEvent) {
        JavaFXUtil.setScene("/view/usuario/main-view.fxml");
    }


    //Combo box
    private void setCombos(){
        estado_combo.getItems().addAll("excelente", "buen", "dañado", "muy dañado");
        soporte_combo.getItems().addAll("DVD", "VHS", "Blu-Ray");
    }
}
