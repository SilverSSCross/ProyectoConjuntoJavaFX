package session;

import lombok.Getter;
import usuario.Usuario;
import util.SessionService;

import java.util.HashMap;

public class SimpleSessionService implements SessionService<Usuario> {
    @Getter
    private static final SimpleSessionService instance = new SimpleSessionService();
    private static Usuario usuarioActivo=null;
    private static HashMap<String, Object> data=new HashMap<String,Object>();


    @Override
    public void login(Usuario u) {
        usuarioActivo=u;
    }

    public void update(Usuario u) {
        usuarioActivo=u;
    }

    @Override
    public boolean isLoggedIn() {
        return usuarioActivo!=null;
    }

    @Override
    public void logout() {
        usuarioActivo=null;
        data.clear();
    }

    @Override
    public Usuario getActive() {
        return usuarioActivo;
    }

    @Override
    public void setObject(String key, Object o) {
        data.put(key,o);
    }

    @Override
    public Object getObject(String key) {
        return data.get(key);
    }
}
