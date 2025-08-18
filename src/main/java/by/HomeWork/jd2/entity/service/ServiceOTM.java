package by.HomeWork.jd2.entity.service;

import by.HomeWork.jd2.entity.onetomany.GenreEntityOTM;
import by.HomeWork.jd2.entity.onetomany.VoteEntityOTM;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

public class ServiceOTM {
    public static void testOneToMany() {
        System.out.println("\n=== Test OneToMany ===");
        EntityManagerFactory emf = Persistence.createEntityManagerFactory("test-pu");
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
            em.close();
            emf.close();
        }
    }
}
