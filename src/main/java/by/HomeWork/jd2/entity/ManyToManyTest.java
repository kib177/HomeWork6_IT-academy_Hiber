package by.HomeWork.jd2.entity;

import by.HomeWork.jd2.entity.manytomany.Genre;
import by.HomeWork.jd2.entity.manytomany.Vote;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;
import org.hibernate.cfg.Environment;

import java.util.Properties;


public class ManyToManyTest {

    public static void main(String[] args) {

        Configuration cfg = ConfManytoMany();

        try (SessionFactory sessionFactory = cfg.buildSessionFactory()) {

            Genre rock = new Genre();
            rock.setName("Rock");

            Genre pop = new Genre();
            pop.setName("Pop");

            Vote vote1 = new Vote();
            vote1.setName("Best of 2025");

            Vote vote2 = new Vote();
            vote2.setName("Summer Hits");

            rock.getVotes().add(vote1);
            rock.getVotes().add(vote2);
            pop.getVotes().add(vote1);

            vote1.getGenres().add(rock);
            vote1.getGenres().add(pop);
            vote2.getGenres().add(rock);


            try (Session session = sessionFactory.openSession()) {
                session.beginTransaction();

                session.persist(rock);
                session.persist(pop);

                session.getTransaction().commit();
            }


            try (Session session = sessionFactory.openSession()) {
                System.out.println("\n===== Genres =====");
                session.createQuery("FROM Genre", Genre.class)
                        .getResultList()
                        .forEach(genre ->
                                System.out.printf("%s: Votes=%d%n",
                                        genre.getName(),
                                        genre.getVotes().size()));

                System.out.println("\n===== Votes =====");
                session.createQuery("FROM Vote", Vote.class)
                        .getResultList()
                        .forEach(vote ->
                                System.out.printf("%s: Genres=%d%n",
                                        vote.getName(),
                                        vote.getGenres().size()));
            }
        }
    }

    public static Configuration ConfManytoMany() {
        Configuration configuration = new Configuration();

        Properties settings = new Properties();
        settings.put(Environment.DRIVER, "org.postgresql.Driver");
        settings.put(Environment.URL, "jdbc:postgresql://localhost:5432/manytomany");
        settings.put(Environment.USER, "postgres");
        settings.put(Environment.PASS, "1998177");
        settings.put(Environment.DIALECT, "org.hibernate.dialect.PostgreSQLDialect");
        settings.put(Environment.SHOW_SQL, "true");
        settings.put(Environment.HBM2DDL_AUTO, "update");

        configuration.setProperties(settings);
        configuration.addAnnotatedClass(Genre.class);
        configuration.addAnnotatedClass(Vote.class);

        return configuration;
    }
}
