package by.HomeWork.jd2.entity.manytomany;

import jakarta.persistence.*;

import java.util.LinkedHashSet;
import java.util.Set;

@Entity
@Table(name = "votes")
public class VoteEntityMTM {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", nullable = false)
    private long id;

    @Column(name = "name", nullable = false, length = 100)
    private String name;


    @ManyToMany(cascade = {CascadeType.DETACH, CascadeType.MERGE, CascadeType.REFRESH})
    @JoinTable(name = "votes_genres",
            joinColumns = @JoinColumn(name = "genre_id"),
            inverseJoinColumns = @JoinColumn(name = "vote_id"),
            uniqueConstraints = {})
    private Set<GenreEntityMTM> genres = new LinkedHashSet<>();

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

    public Set<GenreEntityMTM> getGenres() {
        return genres;
    }

    public void setGenres(Set<GenreEntityMTM> genres) {
        this.genres = genres;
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