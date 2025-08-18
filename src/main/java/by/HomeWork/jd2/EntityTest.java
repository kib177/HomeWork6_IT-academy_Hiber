package by.HomeWork.jd2;

import by.HomeWork.jd2.entity.manytomany.GenreEntityMTM;
import by.HomeWork.jd2.entity.manytomany.VoteEntityMTM;
import by.HomeWork.jd2.entity.onetomany.GenreEntityOTM;
import by.HomeWork.jd2.entity.onetomany.VoteEntityOTM;
import by.HomeWork.jd2.entity.onetoone.GenreEntityOTO;
import by.HomeWork.jd2.entity.onetoone.VoteEntityOTO;
import jakarta.persistence.*;

import java.util.Arrays;

public class EntityTest {

    private static final String PERSISTENCE_UNIT = "test-pu";
    private static EntityManagerFactory emf;

    public static void main(String[] args) {
        try {
            emf = Persistence.createEntityManagerFactory(PERSISTENCE_UNIT);

            testManyToMany();
            testOneToMany();
            testOneToOne();

        } finally {
            if (emf != null) emf.close();
        }
    }

    private static void testManyToMany() {
        EntityManager em = emf.createEntityManager();
        try {
            em.getTransaction().begin();

            GenreEntityMTM genre1 = new GenreEntityMTM();
            genre1.setName("Rock");
            GenreEntityMTM genre2 = new GenreEntityMTM();
            genre2.setName("Jazz");

            VoteEntityMTM vote = new VoteEntityMTM();
            vote.setName("Music Awards");
            vote.getGenres().addAll(Arrays.asList(genre1, genre2));

            em.persist(genre1);
            em.persist(genre2);
            em.persist(vote);

            em.getTransaction().commit();

            em.clear();
            VoteEntityMTM savedVote = em.find(VoteEntityMTM.class, vote.getId());
            System.out.println("ManyToMany: " + savedVote);

        } finally {
            if (em != null) em.close();
        }
    }

    private static void testOneToMany() {
        EntityManager em = emf.createEntityManager();
        try {
            em.getTransaction().begin();

            GenreEntityOTM genre = new GenreEntityOTM();
            genre.setName("Classical");
            em.persist(genre);

            VoteEntityOTM vote1 = new VoteEntityOTM();
            vote1.setName("Vote A");
            VoteEntityOTM vote2 = new VoteEntityOTM();
            vote2.setName("Vote B");

            vote1.setGenres(genre);
            vote2.setGenres(genre);
            genre.getVotes().add(vote1);
            genre.getVotes().add(vote2);

            em.persist(vote1);
            em.persist(vote2);

            em.getTransaction().commit();

            em.clear();
            GenreEntityOTM foundGenre = em.find(GenreEntityOTM.class, genre.getId());
            System.out.println("Genre '" + foundGenre.getName() + "' has votes: " +
                    foundGenre.getVotes().size());

            VoteEntityOTM foundVote = em.find(VoteEntityOTM.class, vote1.getId());
            System.out.println("Vote '" + foundVote.getName() + "' belongs to genre: " +
                    foundVote.getGenres().getName());

        } finally {
            if (em != null) em.close();
        }
    }

    private static void testOneToOne() {
        EntityManager em = emf.createEntityManager();
        try {
            em.getTransaction().begin();

            GenreEntityOTO genre = new GenreEntityOTO();
            genre.setName("Electronic");

            VoteEntityOTO vote = new VoteEntityOTO();
            vote.setName("Special Vote");

            genre.setVotes(vote);
            vote.setGenres(genre);

            em.persist(genre);
            em.persist(vote);

            em.getTransaction().commit();

            em.clear();
            GenreEntityOTO foundGenre = em.find(GenreEntityOTO.class, genre.getId());
            System.out.println("Genre '" + foundGenre.getName() + "' has vote: " +
                    foundGenre.getVotes().getName());

            VoteEntityOTO foundVote = em.find(VoteEntityOTO.class, vote.getId());
            System.out.println("Vote '" + foundVote.getName() + "' belongs to genre: " +
                    foundVote.getGenres().getName());

        } finally {
            if (em != null) em.close();
    }
}
}