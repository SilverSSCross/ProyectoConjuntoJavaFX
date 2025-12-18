package controller;

import copia.Copia;
import copia.CopiaRepository;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.collections.FXCollections;
import pelicula.Pelicula;
import session.SimpleSessionService;
import util.DataProvider;
import util.JavaFXUtil;

import java.net.URL;
import java.util.List;
import java.util.Optional;
import java.util.ResourceBundle;


public class MainController implements Initializable {
    //Iniciar tabla
    @FXML
    private TableView<Copia> general_table;
    @FXML
    private TableColumn<Copia, String> title_col;
    @FXML
    private TableColumn<Copia, String> status_col;
    @FXML
    private TableColumn<Copia, String> support_col;

    //Admin Data
    @FXML
    private Label adminPelicula;


    private ObservableList<Copia> copis;


    //Buttons
    @FXML
    private Button delete_film;
    @FXML
    private Button add_film;
    @FXML
    private Button modify_film;
    @FXML
    private Button detail_film;
    @FXML
    private Button cerrar_sesion;
    @FXML
    private Button undo_delete;
    //Admin
    @FXML
    private Button buttonAdmin;


    //Datos
    CopiaRepository copiaRepository;
    Copia copia_eliminada;


    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        undo_delete.setVisible(false);
        if (!SimpleSessionService.getInstance().getActive().getIsAdmin()) {
            adminPelicula.setVisible(false);
            buttonAdmin.setVisible(false);
        }
        setColumnas();
        cargarDatos();
    }

    public void eliminarButton() {
        Copia copiaSeleccionada = general_table.getSelectionModel().getSelectedItem();
        if (copiaSeleccionada != null) {
            boolean ven=confirmarEliminar();
            if (ven) {
                //Añadirle todos los datos a la copia que se va a guardar
                copia_eliminada=new Copia();
                copia_eliminada.setPelicula(copiaSeleccionada.getPelicula());
                copia_eliminada.setUsuario(copiaSeleccionada.getUsuario());
                copia_eliminada.setStatus(copiaSeleccionada.getStatus());
                copia_eliminada.setPlatform(copiaSeleccionada.getPlatform());

                copiaRepository.delete(copiaSeleccionada);
                cargarDatos();
                undo_delete.setVisible(true);
            }
        } else {
            eliminarWindow();
        }
    }

    public void addButton() {
        JavaFXUtil.setScene("/view/usuario/nueva-copia-view.fxml");
    }

    public void modifyFilm(ActionEvent actionEvent) {
        Copia copiaSeleccionada = general_table.getSelectionModel().getSelectedItem();
        if (copiaSeleccionada != null) {
            SimpleSessionService.getInstance().setObject("copiaSeleccionada", copiaSeleccionada);
            JavaFXUtil.setScene("/view/usuario/modificar-view.fxml");
        } else {
            modificarWindow();
        }
    }

    public void detailButton(ActionEvent actionEvent) {
        Copia copiaSeleccionada = general_table.getSelectionModel().getSelectedItem();
        if (copiaSeleccionada != null) {
            SimpleSessionService.getInstance().setObject("copiaSeleccionada", copiaSeleccionada);
            JavaFXUtil.setScene("/view/usuario/detalles-view.fxml");
        } else {
            mostrarWindow();
        }

    }

    public void cerrarSesion(ActionEvent actionEvent) {
        JavaFXUtil.setScene("/view/usuario/login-view.fxml");
        SimpleSessionService.getInstance().logout();
    }

    public void addNewPelicula(ActionEvent actionEvent) {
        JavaFXUtil.setScene("/view/admin/nueva-pelicula-view.fxml");
    }


    public void undoDelete(ActionEvent actionEvent) {
        copiaRepository.save(copia_eliminada);
        copia_eliminada=null;
        undo_delete.setVisible(false);
        cargarDatos();
    }
    //Crear lista
    private void setColumnas() {
        title_col.setCellValueFactory(cellData ->
                new SimpleStringProperty(cellData.getValue().getPelicula().getTitle())
        );
        status_col.setCellValueFactory(new PropertyValueFactory<>("status"));
        support_col.setCellValueFactory(new PropertyValueFactory<>("platform"));
    }

    //Datos
    private void cargarDatos() {
        int idUser = SimpleSessionService.getInstance().getActive().getId();
        copiaRepository = new CopiaRepository(DataProvider.getSessionFactory());
        List<Copia> copias = copiaRepository.findByUserId(idUser);
        ObservableList<Copia> listaCopias = FXCollections.observableList(copias);
        general_table.setItems(listaCopias);
    }

    //ALERTAS

    //Eliminar
    private void eliminarWindow() {
        Alert alert = new Alert(Alert.AlertType.WARNING);
        alert.setTitle("Advertencia");
        alert.setHeaderText("Advertencia");
        alert.setContentText("Seleccione la copia que quiera eliminar");
        alert.showAndWait();
    }
    //ConfirmacionEliminar
    private Boolean confirmarEliminar(){
        Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
        alert.setTitle("Advertencia");
        alert.setHeaderText("Advertencia");
        alert.setContentText("Seguros que quiere eliminar esta copia?");
        Optional<ButtonType> result = alert.showAndWait();

        return result.get() == ButtonType.OK;
    }

    //Modificar
    private void modificarWindow() {
        Alert alert = new Alert(Alert.AlertType.WARNING);
        alert.setTitle("Advertencia");
        alert.setHeaderText("Advertencia");
        alert.setContentText("Seleccione la copia que quiera modificar");
        alert.showAndWait();
    }

    //Mostrar
    //Errores
    private void mostrarWindow() {
        Alert alert = new Alert(Alert.AlertType.WARNING);
        alert.setTitle("Advertencia");
        alert.setHeaderText("Advertencia");
        alert.setContentText("Seleccione la copia que quiera ver");
        alert.showAndWait();
    }
}
