import javafx.application.Application;
import org.hibernate.SessionFactory;
import usuario.Usuario;
import usuario.UsuarioRepository;
import util.DataProvider;

import java.util.List;

public class Launch {
    public static void main(String[] args) {
        Application.launch(App.class, args);
        /*SessionFactory factory = DataProvider.getSessionFactory();
        UsuarioRepository usuarioRepository = new UsuarioRepository(factory);
        List<Usuario>us=usuarioRepository.findAll();
        for (Usuario u : us) {
            System.out.println(u);
        }*/
    }
}
