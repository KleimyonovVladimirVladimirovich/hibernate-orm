package container.manager;

import entity.Profiles;
import entity.Universities;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class UniversityManager {
    private final SessionFactory sessionFactory;
    private final TransactionalHelper transactional;
    private final ProfileManager profileManager;


    public Universities saveUniversity(Universities universities) {
        return transactional.executeInTransaction(session -> {
          session.persist(universities);
          return universities;
        });

    }
    public void deleteUniversity(Long id) {

        transactional.executeInTransaction(session ->  {
            Universities uniDelete = session.get(Universities.class, id);
            session.remove(uniDelete);
        });
    }
    public Universities getByIdUniversity(Long id) {
        return transactional.executeInTransaction(session -> {
            Universities universityId = session.get(Universities.class, id);
            return universityId;
        });
    }
    public List<Universities> findAll() {
        return transactional.executeInTransaction(session -> {
            List<Universities> allUni = session
                    .createQuery("SELECT s FROM Universities s", Universities.class)
                    .list();
            return allUni;
        });
    }
    public Universities update(Universities universities) {
       return transactional.executeInTransaction(session -> {
             return session.merge(universities);
        });
    }

    public void entityRelation(Universities universities, Profiles profiles) {
        Session session = sessionFactory.openSession();
        session.beginTransaction();
          profiles.setUniversities(universities);
          universities.setProfiles(profiles);
        session.getTransaction().commit();
    }

    public UniversityManager(SessionFactory sessionFactory, TransactionalHelper transactional, ProfileManager profileManager) {
        this.sessionFactory = sessionFactory;
        this.transactional = transactional;
        this.profileManager = profileManager;
    }
}
