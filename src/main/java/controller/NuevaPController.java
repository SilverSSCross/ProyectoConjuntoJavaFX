package controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.*;
import pelicula.Pelicula;
import pelicula.PeliculaRepository;
import util.DataProvider;
import util.JavaFXUtil;

import java.net.URL;
import java.util.ResourceBundle;


public class NuevaPController implements Initializable {
    //Inicializacion para sacar los datos
    @FXML
    private TextField add_title;
    @FXML
    private ComboBox<String> add_genre;
    @FXML
    private Spinner<Integer> add_year;
    @FXML
    private TextArea add_description;
    @FXML
    private TextField add_director;

    //Buttons
    @FXML
    private Button add_film_button;
    @FXML
    private Button volver_button;

    //Extra
    PeliculaRepository peliculaRepository=new PeliculaRepository(DataProvider.getSessionFactory());

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        setCombo();
        setSpinner();
    }

    //Funcion botones
    //Volver al menu
    public void volverMenu(ActionEvent actionEvent) {
        JavaFXUtil.setScene("/view/usuario/main-view.fxml");
    }

    //Añadir pelicula nueva
    public void nuevaPelicula(ActionEvent actionEvent) {
        Pelicula pelicula = new Pelicula();
        if (!comprobarDatos()){
            pelicula.setTitle(add_title.getText());
            pelicula.setGenre(add_genre.getValue());
            pelicula.setYear(add_year.getValue());
            pelicula.setDirector(add_director.getText());
            pelicula.setDescription(add_description.getText());

            peliculaRepository.save(pelicula);

            alertaCreada();
        } else {
            alertaIncompleto();
        }

    }


    //Configuracion
    //ComboBox
    private void setCombo() {
        add_genre.getItems().addAll("Accion", "Romance", "Terror", "Thriller");
    }
    private void setSpinner() {
        SpinnerValueFactory<Integer> valueFactory = new SpinnerValueFactory.IntegerSpinnerValueFactory(1990, 2025, 2025);
        add_year.setValueFactory(valueFactory);
        add_year.setEditable(true);
    }

    //Comprobaciones
    //Todos los datos rellenos
    private Boolean comprobarDatos(){
        return add_title==null || add_genre.getValue() == null || add_year.getValue() == null || add_director == null || add_description == null;
    }
    //Alertas
    //Faltan datos
    private void alertaIncompleto(){
        Alert alert = new Alert(Alert.AlertType.WARNING);
        alert.setTitle("Datos Incompletos");
        alert.setHeaderText("Faltan datos");
        alert.setContentText("Los datos estan inclompletos. Termina de rellenarlos");
        alert.showAndWait();
    }
    //Pelicula creada
    private void alertaCreada(){
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Pelicula Creada");
        alert.setHeaderText("Pelicula Añadida");
        alert.setContentText("La pelicula ha sido añadida");
        alert.showAndWait();
    }
}
