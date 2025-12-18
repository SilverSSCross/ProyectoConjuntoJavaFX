package usuario;

import org.hibernate.Session;
import pelicula.Pelicula;
import util.DataProvider;

public class UsuarioService {
    public Usuario deletePeliculaFromUser(Usuario usuario, Pelicula pelicula) {
        try (Session s = DataProvider.getSessionFactory().openSession()) {
            s.beginTransaction();
            Usuario u = s.find(Usuario.class, usuario.getId());
            Pelicula peliculaAEliminar = s.find(Pelicula.class, pelicula.getId());
        }
        return usuario;
    }
}
