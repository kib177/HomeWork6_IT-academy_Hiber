package by.HomeWork.jd2.entity.onetoone;

import jakarta.persistence.*;

@Entity
@Table(name = "votes")
public class VoteEntityOTO {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    @Column(name = "name", nullable = false, length = 100)
    private String name;

    @OneToOne (optional = false, cascade = CascadeType.ALL)
    @JoinTable(name = "votes_genres_OTO",
            joinColumns = @JoinColumn(name = "vote_id"),
            inverseJoinColumns = @JoinColumn(name = "genre_id"))
    private GenreEntityOTO genres;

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

    public GenreEntityOTO getGenres() {
        return genres;
    }

    public void setGenres(GenreEntityOTO genres) {
        this.genres = genres;
    }

    @Override
    public String toString() {
        return "Vote {" +
                " id = " + id +
                ", name ='" + name + '\'' +
                '}';
    }
}