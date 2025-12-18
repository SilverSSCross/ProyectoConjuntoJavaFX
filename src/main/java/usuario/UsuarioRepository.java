package usuario;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import util.Repository;

import org.hibernate.query.Query;
import java.util.List;
import java.util.Optional;

public class UsuarioRepository implements Repository<Usuario> {

    private SessionFactory sessionFactory;

    public UsuarioRepository(SessionFactory sessionFactory) {
        this.sessionFactory = sessionFactory;
    }

    @Override
    public Usuario save(Usuario entity) {
        try(Session session=sessionFactory.openSession()){
            session.beginTransaction();
            session.persist(entity);
            session.getTransaction().commit();
        }
        return null;
    }

    @Override
    public Optional<Usuario> delete(Usuario entity) {
        return Optional.empty();
    }

    @Override
    public Optional<Usuario> deleteById(Long id) {
        return Optional.empty();
    }

    @Override
    public Optional<Usuario> findById(Long id) {
        return Optional.empty();
    }

    @Override
    public List<Usuario> findAll() {
        try (Session session = sessionFactory.openSession()) {
            return session.createQuery("from Usuario", Usuario.class).list();
        }
    }

    @Override
    public Long count() {
        return 0L;
    }

    public Optional<Usuario> findByUsername(String username) {
        try(Session session= sessionFactory.openSession()){
            Query<Usuario> q=session.createQuery("from Usuario where user_name=:user_name",Usuario.class);
            q.setParameter("user_name",username);
            return Optional.ofNullable(q.uniqueResult());
        }
    }
}
