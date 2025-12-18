package controller;

import copia.Copia;
import copia.CopiaRepository;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import pelicula.Pelicula;
import pelicula.PeliculaRepository;
import session.SimpleSessionService;
import usuario.Usuario;
import util.DataProvider;
import util.JavaFXUtil;

import java.io.IOException;
import java.net.URL;
import java.util.List;
import java.util.ResourceBundle;

public class CopiaController implements Initializable {
    //Tabla
    @FXML
    private TableView<Pelicula> new_film_table;
    @FXML
    private TableColumn<Pelicula, Integer> id_col;
    @FXML
    private TableColumn<Pelicula, String> title_col;
    @FXML
    private TableColumn<Pelicula, String> genre_col;
    @FXML
    private TableColumn<Pelicula, String> year_col;
    @FXML
    private TableColumn<Pelicula, String> description_col;
    @FXML
    private TableColumn<Pelicula, String> director_col;

    private ObservableList<Pelicula> peliculas;

    //Datos
    @FXML
    private ComboBox<String> estado_combo;
    @FXML
    private ComboBox<String> soporte_combo;

    //Buttons
    @FXML
    private Button add_pelicula;
    @FXML
    private Button volver_button;

    //Datos
    PeliculaRepository peliculaRepository;
    CopiaRepository copiaRepository;

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        setColumnas();
        setCombos();
        cargarDatos();
    }

    //Button function
    public void add_pelicula(){
        if (comprobarDatos()){
            alertaIncompleto();
        }else{
            //Inicio
            copiaRepository= new CopiaRepository(DataProvider.getSessionFactory());

            //Creo el objeto
            Copia copia = new Copia();
            Usuario usuario=SimpleSessionService.getInstance().getActive();
            copia.setPelicula(new_film_table.getSelectionModel().getSelectedItem());
            copia.setUsuario(usuario);
            copia.setStatus(estado_combo.getSelectionModel().getSelectedItem());
            copia.setPlatform(soporte_combo.getSelectionModel().getSelectedItem());
            copiaRepository.save(copia);
            alertaCreada();
        }

    }
    public void volverButton(ActionEvent event) {
        JavaFXUtil.setScene("/view/usuario/main-view.fxml");
    }

    //Crear lista
    //Configuracion
    //Tabla
    private void setColumnas(){
        id_col.setCellValueFactory(new PropertyValueFactory<>("id"));
        title_col.setCellValueFactory(new PropertyValueFactory<>("title"));
        genre_col.setCellValueFactory(new PropertyValueFactory<>("genre"));
        year_col.setCellValueFactory(new PropertyValueFactory<>("year"));
        description_col.setCellValueFactory(new PropertyValueFactory<>("description"));
        director_col.setCellValueFactory(new PropertyValueFactory<>("director"));
    }
    //Combo box
    private void setCombos(){
        estado_combo.getItems().addAll("excelente", "bueno", "dañado", "muy dañado");
        soporte_combo.getItems().addAll("DVD", "VHS", "Blu-Ray");
    }

    public void cargarDatos(){
        peliculaRepository= new PeliculaRepository(DataProvider.getSessionFactory());
        List<Pelicula> peliculas = peliculaRepository.findAll();
        ObservableList<Pelicula>listaCopias = FXCollections.observableList(peliculas);
        new_film_table.setItems(listaCopias);
    }

    private Boolean comprobarDatos(){
        Pelicula pelicula = new_film_table.getSelectionModel().getSelectedItem();
        return pelicula==null || estado_combo.getValue() == null || soporte_combo.getValue() == null;
    }


    //Alertas
    //Datos incompletos
    private void alertaIncompleto(){
        Alert alert = new Alert(Alert.AlertType.WARNING);
        alert.setTitle("Datos Incompletos");
        alert.setHeaderText("Faltan datos");
        alert.setContentText("Los datos estan inclompletos. Termina de rellenarlos");
        alert.showAndWait();
    }
    //Pelicula añadida
    private void alertaCreada(){
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Copia Creada");
        alert.setHeaderText("Copia Añadida");
        alert.setContentText("Tu copia ha sido añadida");
        alert.showAndWait();
    }
}
