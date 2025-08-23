package container.manager;

import entity.Profiles;
import entity.Universities;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.springframework.stereotype.Repository;

@Repository
public class ProfileManager {

    private final SessionFactory sessionFactory;
    private final TransactionalHelper transactional;


    public ProfileManager(SessionFactory sessionFactory, TransactionalHelper transactional) {
        this.sessionFactory = sessionFactory;
        this.transactional = transactional;
    }

    public Profiles saveProfile(Profiles profiles) {
       return transactional.executeInTransaction(session -> {
           session.persist(profiles);
           return profiles;
       });
    }
    public Profiles getByIdProfiles(Long id) {
        return transactional.executeInTransaction(session -> {
            Profiles profilesId = session.get(Profiles.class, id);
            return profilesId;
        });
    }
}
