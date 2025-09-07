package container;

import entity.Universities;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.Properties;

@Configuration
public class HibernateConfig {

    @Bean
     public static SessionFactory getCurrentSessionFromConfig() {
        org.hibernate.cfg.Configuration config = new org.hibernate.cfg.Configuration();
        config.configure();
        SessionFactory sessionFactory = config.buildSessionFactory();
        return sessionFactory;
    }
    
}
