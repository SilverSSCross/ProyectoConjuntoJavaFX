package copia;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.query.Query;
import util.Repository;

import java.util.List;
import java.util.Optional;

public class CopiaRepository implements Repository<Copia> {

    private SessionFactory sessionFactory;

    public CopiaRepository(SessionFactory sessionFactory) {
        this.sessionFactory = sessionFactory;
    }

    @Override
    public Copia save(Copia entity) {
        try(Session session = sessionFactory.openSession()){
            session.beginTransaction();
            session.persist(entity);
            session.getTransaction().commit();
            return entity;
        }
    }

    @Override
    public Optional<Copia> delete(Copia entity) {
        try(Session session = sessionFactory.openSession()){
            session.beginTransaction();
            session.remove(entity);
            session.getTransaction().commit();
            return Optional.of(entity);
        }
    }

    @Override
    public Optional<Copia> deleteById(Long id) {
        return Optional.empty();
    }

    @Override
    public Optional<Copia> findById(Long id) {
        return Optional.empty();
    }

    @Override
    public List<Copia> findAll() {
        try(Session session = sessionFactory.openSession()) {
            return session.createQuery("from Copia", Copia.class).list();
        }
    }

    public List<Copia> findByUserId(int idUser) {
        Session session = sessionFactory.openSession();

        try {
            Query<Copia> query = session.createQuery(
                    "FROM Copia c JOIN FETCH c.pelicula WHERE c.usuario.id = :uid",
                    Copia.class
            );
            query.setParameter("uid", idUser);

            return query.getResultList();

        } finally {
            session.close();
        }
    }

    @Override
    public Long count() {
        return 0L;
    }
}
