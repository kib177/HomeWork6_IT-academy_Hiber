package by.HomeWork.jd2.entity.onetomany;

import jakarta.persistence.*;

@Entity
@Table(name = "votes")
public class VoteEntityOTM {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", nullable = false)
    private long id;

    @Column(name = "name", nullable = false, length = 100)
    private String name;

    @ManyToOne (cascade = CascadeType.ALL)
    @JoinTable(name = "votes_genres",
            joinColumns = @JoinColumn(name = "vote_id"),
            inverseJoinColumns = @JoinColumn(name = "genre_id"))
    private GenreEntityOTM genres;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public GenreEntityOTM getGenres() {
        return genres;
    }

    public void setGenres(GenreEntityOTM genre) {
        this.genres = genre;
    }

    @Override
    public String toString() {
        return "Vote {" +
                " id = " + id +
                ", name ='" + name + '\'' +
                ", genres = " + genres +
                '}';
    }
}