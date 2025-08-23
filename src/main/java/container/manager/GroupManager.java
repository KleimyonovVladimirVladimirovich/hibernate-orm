package container.manager;

import entity.Group;
import entity.Profiles;
import entity.Universities;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class GroupManager {

    private final SessionFactory sessionFactory;
    private final TransactionalHelper transaction;

    public GroupManager(SessionFactory sessionFactory, TransactionalHelper transaction) {
        this.sessionFactory = sessionFactory;
        this.transaction = transaction;
    }

    public Group saveGroup(Group group) {
        return transaction.executeInTransaction(session -> {
            session.persist(group);
            return group;
        });
    }

    public List<Group> findAll() {
        try (Session session = sessionFactory.openSession()) {
            return session.createQuery("""
                            SELECT g FROM Group g left join fetch g.universitiesList s
                            left join fetch s.profiles
                            """, Group.class)
                       .list();
        }
    }

    public void entityRelationGroup(Universities universities, Group group) {
        Session session = sessionFactory.openSession();
        session.beginTransaction();
        group.setUniversitiesList(List.of(universities));
        session.getTransaction().commit();
    }
}
