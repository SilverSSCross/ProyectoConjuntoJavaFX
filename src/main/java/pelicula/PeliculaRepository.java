package pelicula;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import util.Repository;

import java.util.List;
import java.util.Optional;

public class PeliculaRepository implements Repository<Pelicula> {

    private SessionFactory sessionFactory;

    public PeliculaRepository(SessionFactory sessionFactory) {
        this.sessionFactory = sessionFactory;
    }

    @Override
    public Pelicula save(Pelicula entity) {
        try (Session session = sessionFactory.openSession()) {
            session.beginTransaction();
            session.persist(entity);
            session.getTransaction().commit();
            return entity;
        }
    }

    @Override
    public Optional<Pelicula> delete(Pelicula entity) {
        return Optional.empty();
    }

    @Override
    public Optional<Pelicula> deleteById(Long id) {
        try (Session session = sessionFactory.openSession()) {
            Pelicula peli = session.find(Pelicula.class, id);
            if (peli != null) {
                session.beginTransaction();
                session.remove(peli);
                session.getTransaction().commit();
            }
            return Optional.ofNullable(peli);
        }
    }

    @Override
    public Optional<Pelicula> findById(Long id) {
        return Optional.empty();
    }

    @Override
    public List<Pelicula> findAll() {
        try (Session session = sessionFactory.openSession()) {
            return session.createQuery("from Pelicula", Pelicula.class).list();
        }
    }

    @Override
    public Long count() {
        return 0L;
    }
}
