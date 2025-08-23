package container;

import container.manager.CourseManager;
import container.manager.GroupManager;
import container.manager.ProfileManager;
import entity.Course;
import entity.Group;
import entity.Profiles;
import entity.Universities;
import container.manager.UniversityManager;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.stereotype.Component;

import java.nio.file.attribute.GroupPrincipal;
import java.util.List;


@Component
public class Service {
    public static void main(String[] args) {
     AnnotationConfigApplicationContext context =
             new AnnotationConfigApplicationContext("container");

     SessionFactory sessionFactory = context.getBean(SessionFactory.class);

     UniversityManager universityManager = context.getBean(UniversityManager.class);
     GroupManager groupManager = context.getBean(GroupManager.class);
     ProfileManager profileManager = context.getBean(ProfileManager.class);
     CourseManager courseManager = context.getBean(CourseManager.class);

        Group group = new Group("1",2023L);
        Group group1 = new Group("2", 2024L);


     Universities universities = new Universities("SPbU", "301", "22.000", "4.7", "5.0",group);
     Universities universities1 = new Universities("MSU", "259", "", "", "",group);
     Universities universities2 = new Universities("MIPFI", "150", "", "", "",group1);

        Profiles profiles = new Profiles("ул.Менделеевская 5","3200$","Hic tuta perrenat",universities);
        Profiles profiles1 = new Profiles("ул.Анонимусов","2200$","Chinazes",universities1);

        Course course = new Course("Math", "applied science");
        Course course1 = new Course("Physics", "applied science");
        Course course2 = new Course("English", "Graduation");
        universityManager.entityRelation(universities, profiles);
        universityManager.entityRelation(universities1, profiles1);

        groupManager.saveGroup(group);
        groupManager.saveGroup(group1);

       universityManager.saveUniversity(universities);
       universityManager.saveUniversity(universities1);
       universityManager.saveUniversity(universities2);




        groupManager.entityRelationGroup(universities,group); //        group.setUniversitiesList(List.of(universities));
        groupManager.entityRelationGroup(universities1,group);  //        group.setUniversitiesList(List.of(universities1));
        groupManager.entityRelationGroup(universities2,group1); //        group1.setUniversitiesList(List.of(universities2));
//        profiles.setUniversities(universities);
//        universities.setProfiles(profiles);

//       var session = sessionFactory.openSession();
//       group = session.get(Group.class, 1L);
//       List<Universities> universitiesList = group.getUniversitiesList();
//       session.close();   <<<1>>>

//        var session = sessionFactory.openSession();
//        group = session.get(Group.class, 1L);
//        session.close();
//        List<Universities> universitiesList = group.getUniversitiesList();
//        universitiesList.forEach(t -> System.out.println(universitiesList));  //example exception LaziInitial
          //решение этой проблемы - fetch = FetchType.EAGER

        System.out.println("----".repeat(50));
        groupManager.findAll();   //Problem n+1 запроса, решение fetch = FetchType.Lazy (но он не спасает он n+1 запроса)

        courseManager.saveCourse(course);
        courseManager.saveCourse(course1);
        courseManager.saveCourse(course2);
        System.out.println("----".repeat(50));
        courseManager.enrollUnviversityToCourse(1L, 1L);
        courseManager.enrollUnviversityToCourse(2L, 1L);
        courseManager.enrollUnviversityToCourse(3L, 1L);

        universities = universityManager.getByIdUniversity(1L);
        universities.getCourseList().add(course);
        universities.getCourseList().add(course1);
        universities.getCourseList().add(course2);

        System.out.println(universities);





//        profiles.setUniversities(universities);
//        universities.setProfiles(profiles);
//        profiles.setUniversities(universities1);
//        universities1.setProfiles(profiles1);
        //Явно должны прописать связь между Uni - profiles.


//        profileManager.saveProfile(profiles);
//        profileManager.saveProfile(profiles1);







    }
}
