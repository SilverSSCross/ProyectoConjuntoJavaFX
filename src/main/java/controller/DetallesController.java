package controller;

import copia.Copia;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import session.SimpleSessionService;
import util.JavaFXUtil;

import java.net.URL;
import java.util.ResourceBundle;

public class DetallesController implements Initializable {
    //Todos los Labels para mostrar detalles
    @FXML
    private Label id_details;
    @FXML
    private Label title_details;
    @FXML
    private Label genre_details;
    @FXML
    private Label year_details;
    @FXML
    private Label description_details;
    @FXML
    private Label director_details;
    @FXML
    private Label platform_details;
    @FXML
    private Label status_details;

    //Button
    @FXML
    private Button volver_button;

    //Datos
    private Copia copiaSeleccionada= (Copia) SimpleSessionService.getInstance().getObject("copiaSeleccionada");

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        id_details.setText(String.valueOf(copiaSeleccionada.getPelicula().getId()));
        title_details.setText(copiaSeleccionada.getPelicula().getTitle());
        genre_details.setText(copiaSeleccionada.getPelicula().getGenre());
        year_details.setText(String.valueOf(copiaSeleccionada.getPelicula().getYear()));
        description_details.setText(copiaSeleccionada.getPelicula().getDescription());
        director_details.setText(copiaSeleccionada.getPelicula().getDirector());
        platform_details.setText(copiaSeleccionada.getPlatform());
        status_details.setText(copiaSeleccionada.getStatus());
    }

    public void volverButton(ActionEvent actionEvent) {
        JavaFXUtil.setScene("/view/usuario/main-view.fxml");
    }
}
