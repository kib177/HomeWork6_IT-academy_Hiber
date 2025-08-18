package by.HomeWork.jd2.entity.service;

import by.HomeWork.jd2.entity.manytomany.GenreEntityMTM;
import by.HomeWork.jd2.entity.manytomany.VoteEntityMTM;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

public class ServiceMTM {
    private static void testManyToMany() {
        System.out.println("\n=== Test ManyToMany ===");
        EntityManagerFactory emf = Persistence.createEntityManagerFactory("test-pu");
        EntityManager em = emf.createEntityManager();

        try {
            em.getTransaction().begin();

            GenreEntityMTM genre1 = new GenreEntityMTM();
            genre1.setName("Rock");
            em.persist(genre1);

            GenreEntityMTM genre2 = new GenreEntityMTM();
            genre2.setName("Jazz");
            em.persist(genre2);

            VoteEntityMTM vote1 = new VoteEntityMTM();
            vote1.setName("Vote 1");
            VoteEntityMTM vote2 = new VoteEntityMTM();
            vote2.setName("Vote 2");

            vote1.getGenres().add(genre1);
            vote1.getGenres().add(genre2);
            vote2.getGenres().add(genre1);

            em.persist(vote1);
            em.persist(vote2);

            em.getTransaction().commit();

            em.clear();
            VoteEntityMTM foundVote = em.find(VoteEntityMTM.class, vote1.getId());
            System.out.println("Vote '" + foundVote.getName() + "' has genres: " +
                    foundVote.getGenres().size());

            GenreEntityMTM foundGenre = em.find(GenreEntityMTM.class, genre1.getId());
            System.out.println("Genre '" + foundGenre.getName() + "' has votes: " +
                    foundGenre.getVotes().size());

        } finally {
            em.close();
            emf.close();
        }
    }
}
