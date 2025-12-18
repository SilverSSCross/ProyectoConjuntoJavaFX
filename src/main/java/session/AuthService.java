package session;

import usuario.Usuario;
import usuario.UsuarioRepository;

import java.util.Optional;

public class AuthService {
    UsuarioRepository usuarioRepository;

    public AuthService(UsuarioRepository usuarioRepository) {
        this.usuarioRepository = usuarioRepository;
    }

    public Optional<Usuario> validarUsuario(String username, String password) {
        Optional<Usuario> usuario = usuarioRepository.findByUsername(username);
        if(usuario.isPresent()){
            if(usuario.get().getPassword().equals(password)){
                return usuario;
            } else {
                return Optional.empty();
            }
        }
        return usuario;
    }
}
