package by.HomeWork.jd2.repository;

import by.HomeWork.jd2.entity.manytomany.GenreEntityMTM;
import by.HomeWork.jd2.entity.manytomany.VoteEntityMTM;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.TypedQuery;

public class RepositoryMTM {
    public static void testManyToMany(EntityManager em, EntityManagerFactory emf) {
        System.out.println("\n=== Test ManyToMany ===");


        try {
            em.getTransaction().begin();

            GenreEntityMTM genre1 = new GenreEntityMTM();
            genre1.setName("Рок");

            GenreEntityMTM genre2 = new GenreEntityMTM();
            genre2.setName("Джаз");

            VoteEntityMTM vote1 = new VoteEntityMTM();
            vote1.setName("Лучший жанр 2023");

            VoteEntityMTM vote2 = new VoteEntityMTM();
            vote2.setName("Исторические жанры");

            vote1.getGenres().add(genre1);
            vote1.getGenres().add(genre2);
            vote2.getGenres().add(genre1);

            em.persist(genre1);
            em.persist(genre2);
            em.persist(vote1);
            em.persist(vote2);

            em.getTransaction().commit();
            em.clear();

            TypedQuery<VoteEntityMTM> query = em.createQuery(
                    "SELECT v FROM VoteEntityMTM v", VoteEntityMTM.class);
            for (VoteEntityMTM v : query.getResultList()) {
                System.out.println("Vote: " + v.getName());
                for (GenreEntityMTM g : v.getGenres()) {
                    System.out.println(" - Genre: " + g.getName());
                }
            }

        } catch (Exception e) {
            em.getTransaction().rollback();
            e.printStackTrace();
        } finally {
            em.close();
            emf.close();
        }
    }
}
