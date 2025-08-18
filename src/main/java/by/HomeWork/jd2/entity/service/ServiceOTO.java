package by.HomeWork.jd2.entity.service;

import by.HomeWork.jd2.entity.onetoone.GenreEntityOTO;
import by.HomeWork.jd2.entity.onetoone.VoteEntityOTO;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

public class ServiceOTO {
    public static void testOneToOne() {
        System.out.println("\n=== Test OneToOne ===");
        EntityManagerFactory emf = Persistence.createEntityManagerFactory("test-pu");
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
            em.close();
            emf.close();
        }
    }
}
