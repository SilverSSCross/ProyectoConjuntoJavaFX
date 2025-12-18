import javafx.application.Application;
import javafx.stage.Stage;
import util.JavaFXUtil;
import util.SoundUtil;


public class App extends Application {
    @Override
    public void start(Stage primaryStage) throws Exception {
        JavaFXUtil.initStage(primaryStage);

        //Sonido para toda la aplicacion
        SoundUtil.initialize();
        SoundUtil.playMedia();
        JavaFXUtil.setScene("/view/usuario/login-view.fxml");
    }
}
