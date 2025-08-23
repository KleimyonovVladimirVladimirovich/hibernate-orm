package container.manager;

import entity.Course;
import entity.Universities;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.springframework.stereotype.Repository;

@Repository
public class CourseManager {
    private final SessionFactory sessionFactory;
    private final TransactionalHelper transaction;



    public Course saveCourse(Course course) {
        return transaction.executeInTransaction(session -> {
            session.persist(course);
            return course;
        });
    }

    public CourseManager(SessionFactory sessionFactory, TransactionalHelper transaction) {
        this.sessionFactory = sessionFactory;
        this.transaction = transaction;
    }

    public void enrollUnviversityToCourse(Long courseId, Long unversityId) {
        transaction.executeInTransaction(session ->  {
//            var universities = session.get(Universities.class, unversityId);
//            var course = session.get(Course.class, courseId);
//            universities.getCourseList().add(course);

            String sql = """
                    INSERT INTO university_courses(course_id, university_id)
                     VALUES(:courseId, :universityId);
                    """;
            session.createNativeQuery(sql, Void.class)
                    .setParameter("courseId", courseId)
                    .setParameter("universityId", unversityId)
                    .executeUpdate();
        });

    }
}
